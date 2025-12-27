@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailScreen(
    state: RecipeState,
    onRefresh: () -> Unit
) {
    Scaffold { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                // Case A: Loading
                state.isLoading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                // Case B: Error
                state.error.isNotBlank() -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = state.error, color = MaterialTheme.colorScheme.error)
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = onRefresh) {
                            Text("Retry Connection")
                        }
                    }
                }

                // Case C: Success
                state.recipe != null -> {
                    RecipeContent(recipe = state.recipe)
                }
            }
        }
    }
}

@Composable
fun RecipeContent(recipe: Recipe) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text(text = recipe.title, style = MaterialTheme.typography.headlineMedium)
            Text(text = recipe.description, style = MaterialTheme.typography.bodyMedium)
            // Render ingredients and instructions here...
        }
    }
}