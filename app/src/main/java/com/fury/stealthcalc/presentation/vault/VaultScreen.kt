package com.fury.stealthcalc.presentation.vault

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import coil.request.videoFrameMillis
import androidx.compose.ui.platform.LocalContext
import java.io.File
import com.fury.stealthcalc.ui.theme.SurfaceDark

import androidx.activity.compose.BackHandler

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun VaultScreen(
    viewModel: VaultViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onNavigateToMediaViewer: (Int) -> Unit
) {
    val vaultMedia by viewModel.vaultMedia.collectAsState()
    val isImporting by viewModel.isImporting.collectAsState()
    val context = LocalContext.current

    var currentFolder by remember { mutableStateOf<String?>(null) }
    var isSelectionMode by remember { mutableStateOf(false) }
    var selectedMediaIds by remember { mutableStateOf<Set<Int>>(emptySet()) }
    var showMenu by remember { mutableStateOf(false) }
    var showPasswordDialog by remember { mutableStateOf(false) }

    BackHandler(enabled = currentFolder != null || isSelectionMode) {
        if (isSelectionMode) {
            isSelectionMode = false
            selectedMediaIds = emptySet()
        } else {
            currentFolder = null
        }
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == android.app.Activity.RESULT_OK) {
            val clipData = result.data?.clipData
            val uris = mutableListOf<android.net.Uri>()
            if (clipData != null) {
                for (i in 0 until clipData.itemCount) {
                    uris.add(clipData.getItemAt(i).uri)
                }
            } else {
                result.data?.data?.let { uris.add(it) }
            }
            if (uris.isNotEmpty()) {
                viewModel.importMedia(uris)
            }
        }
    }

    Scaffold(
        topBar = {
            if (isSelectionMode) {
                TopAppBar(
                    title = { Text("${selectedMediaIds.size} Selected", color = Color.White) },
                    navigationIcon = {
                        IconButton(onClick = { 
                            isSelectionMode = false
                            selectedMediaIds = emptySet()
                        }) {
                            Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White)
                        }
                    },
                    actions = {
                        val currentFilteredMedia = vaultMedia.filter { if (currentFolder == "Pictures") !it.isVideo else it.isVideo }
                        IconButton(onClick = {
                            if (selectedMediaIds.size == currentFilteredMedia.size) {
                                selectedMediaIds = emptySet()
                            } else {
                                selectedMediaIds = currentFilteredMedia.mapNotNull { it.id }.toSet()
                            }
                        }) {
                            Icon(Icons.Default.SelectAll, contentDescription = "Select All", tint = Color.White)
                        }
                        IconButton(onClick = {
                            if (selectedMediaIds.isNotEmpty()) {
                                val itemsToDelete = vaultMedia.filter { selectedMediaIds.contains(it.id) }
                                viewModel.deleteMediaList(itemsToDelete)
                                isSelectionMode = false
                                selectedMediaIds = emptySet()
                            }
                        }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
                )
            } else {
                TopAppBar(
                    title = { Text(currentFolder ?: "Hidden Gallery", color = Color.White) },
                    navigationIcon = {
                        IconButton(onClick = {
                            if (currentFolder != null) {
                                currentFolder = null
                            } else {
                                onNavigateBack()
                            }
                        }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                    },
                    actions = {
                        Box {
                            IconButton(onClick = { showMenu = true }) {
                                Icon(Icons.Default.MoreVert, contentDescription = "Menu", tint = Color.White)
                            }
                            DropdownMenu(
                                expanded = showMenu,
                                onDismissRequest = { showMenu = false }
                            ) {
                                if (currentFolder != null && vaultMedia.any { if (currentFolder == "Pictures") !it.isVideo else it.isVideo }) {
                                    DropdownMenuItem(
                                        text = { Text("Select Items") },
                                        onClick = {
                                            showMenu = false
                                            isSelectionMode = true
                                        }
                                    )
                                }
                                DropdownMenuItem(
                                    text = { Text("Change Password") },
                                    onClick = {
                                        showMenu = false
                                        showPasswordDialog = true
                                    }
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Black
                    )
                )
            }
        },
        floatingActionButton = {
            if (!isSelectionMode) {
                if (currentFolder != null) {
                    FloatingActionButton(
                        onClick = {
                            val intent = android.content.Intent(android.content.Intent.ACTION_GET_CONTENT).apply {
                                type = if (currentFolder == "Pictures") "image/*" else "video/*"
                                putExtra(android.content.Intent.EXTRA_ALLOW_MULTIPLE, true)
                                addCategory(android.content.Intent.CATEGORY_OPENABLE)
                            }
                            launcher.launch(intent)
                        },
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = Color.White
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Add Media")
                    }
                } else {
                    FloatingActionButton(
                        onClick = {
                            val intent = android.content.Intent(android.content.Intent.ACTION_GET_CONTENT).apply {
                                type = "*/*"
                                putExtra(android.content.Intent.EXTRA_MIME_TYPES, arrayOf("image/*", "video/*"))
                                putExtra(android.content.Intent.EXTRA_ALLOW_MULTIPLE, true)
                                addCategory(android.content.Intent.CATEGORY_OPENABLE)
                            }
                            launcher.launch(intent)
                        },
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = Color.White
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Add Media")
                    }
                }
            }
        },
        containerColor = Color.Black
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            if (currentFolder == null) {
                // Folder View
                val pictureCount = vaultMedia.count { !it.isVideo }
                val videoCount = vaultMedia.count { it.isVideo }
                
                Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).clickable { currentFolder = "Pictures" },
                        colors = CardDefaults.cardColors(containerColor = SurfaceDark)
                    ) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Folder, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text("Pictures", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                Text("$pictureCount items", color = Color.Gray, fontSize = 14.sp)
                            }
                        }
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { currentFolder = "Videos" },
                        colors = CardDefaults.cardColors(containerColor = SurfaceDark)
                    ) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Folder, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text("Videos", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                Text("$videoCount items", color = Color.Gray, fontSize = 14.sp)
                            }
                        }
                    }
                }
            } else {
                // Grid View
                val filteredMedia = vaultMedia.filter { 
                    if (currentFolder == "Pictures") !it.isVideo else it.isVideo 
                }

                if (filteredMedia.isEmpty() && !isImporting) {
                    Text(
                        text = "No hidden $currentFolder yet. Tap + to add.",
                        color = Color.Gray,
                        fontSize = 16.sp,
                        modifier = Modifier.align(Alignment.Center)
                    )
                } else {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(3),
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(2.dp),
                        horizontalArrangement = Arrangement.spacedBy(2.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        items(filteredMedia) { media ->
                            val isSelected = selectedMediaIds.contains(media.id)
                            Box(
                                modifier = Modifier
                                    .aspectRatio(1f)
                                    .background(SurfaceDark)
                                    .clip(RoundedCornerShape(4.dp))
                                    .border(
                                        width = if (isSelected) 3.dp else 0.dp,
                                        color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                                        shape = RoundedCornerShape(4.dp)
                                    )
                                    .combinedClickable(
                                        onClick = {
                                            if (isSelectionMode) {
                                                selectedMediaIds = if (isSelected) {
                                                    selectedMediaIds - media.id!!
                                                } else {
                                                    selectedMediaIds + media.id!!
                                                }
                                            } else {
                                                onNavigateToMediaViewer(media.id!!)
                                            }
                                        },
                                        onLongClick = {
                                            if (!isSelectionMode) {
                                                isSelectionMode = true
                                                selectedMediaIds = setOf(media.id!!)
                                            }
                                        }
                                    )
                            ) {
                                val model = ImageRequest.Builder(context)
                                    .data(File(media.internalPath))
                                    .apply {
                                        if (media.isVideo) {
                                            videoFrameMillis(1000)
                                        }
                                    }
                                    .build()

                                AsyncImage(
                                    model = model,
                                    contentDescription = "Media Thumbnail",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize().let {
                                        if (isSelected) it.padding(8.dp).clip(RoundedCornerShape(8.dp)) else it
                                    }
                                )

                                if (media.isVideo) {
                                    Icon(
                                        imageVector = Icons.Default.PlayCircleOutline,
                                        contentDescription = "Video",
                                        tint = Color.White,
                                        modifier = Modifier
                                            .align(Alignment.BottomStart)
                                            .padding(4.dp)
                                            .size(24.dp)
                                    )
                                }

                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = "Selected",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (isImporting) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.6f)),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            }
        }
        
        if (showPasswordDialog) {
            var newPassword by remember { mutableStateOf("") }
            var confirmPassword by remember { mutableStateOf("") }
            var errorMessage by remember { mutableStateOf<String?>(null) }

            AlertDialog(
                onDismissRequest = { showPasswordDialog = false },
                title = { Text("Change Vault Password") },
                text = {
                    Column {
                        OutlinedTextField(
                            value = newPassword,
                            onValueChange = { newPassword = it },
                            label = { Text("New Password") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = confirmPassword,
                            onValueChange = { confirmPassword = it },
                            label = { Text("Confirm Password") },
                            singleLine = true,
                            isError = errorMessage != null,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
                        )
                        if (errorMessage != null) {
                            Text(errorMessage!!, color = Color.Red, fontSize = 12.sp)
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = {
                        if (newPassword.isBlank()) {
                            errorMessage = "Password cannot be empty"
                        } else if (!newPassword.all { it.isDigit() }) {
                            errorMessage = "Password can only contain numbers"
                        } else if (newPassword.length < 4 || newPassword.length > 12) {
                            errorMessage = "Password must be 4 to 12 numbers"
                        } else if (newPassword != confirmPassword) {
                            errorMessage = "Passwords do not match"
                        } else {
                            viewModel.changeVaultPassword(newPassword)
                            showPasswordDialog = false
                        }
                    }) {
                        Text("Save", color = MaterialTheme.colorScheme.primary)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showPasswordDialog = false }) {
                        Text("Cancel", color = Color.Gray)
                    }
                }
            )
        }
    }
}
