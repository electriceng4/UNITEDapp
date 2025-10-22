package com.example.magaassistant.feature.inbox

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.magaassistant.R
import com.example.magaassistant.core.model.IngestItem
import com.example.magaassistant.feature.components.EmptyState
import com.example.magaassistant.util.DateUtils
import com.example.magaassistant.viewmodel.InboxViewModel
import com.example.magaassistant.viewmodel.MagaViewModelFactory

@Composable
fun InboxRoute(
    modifier: Modifier = Modifier,
    viewModel: InboxViewModel = viewModel(factory = MagaViewModelFactory())
) {
    val items by viewModel.items.collectAsStateWithLifecycle()
    val query by viewModel.searchQuery.collectAsStateWithLifecycle()

    InboxScreen(
        items = items,
        query = query,
        onQueryChange = viewModel::updateQuery,
        modifier = modifier
    )
}

@Composable
private fun InboxScreen(
    items: List<IngestItem>,
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(text = stringResource(id = R.string.search_hint)) },
            singleLine = true
        )

        if (items.isEmpty()) {
            EmptyState(modifier = Modifier.fillMaxWidth())
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items) { item ->
                    IngestCard(item = item)
                }
            }
        }
    }
}

@Composable
private fun IngestCard(item: IngestItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = androidx.compose.material3.MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = item.title, style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
            Text(
                text = item.content,
                style = androidx.compose.material3.MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(
                text = DateUtils.formatDate(item.createdAt),
                style = androidx.compose.material3.MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Light),
                modifier = Modifier.padding(top = 8.dp)
            )
            if (item.tags.isNotEmpty()) {
                Text(
                    text = "Tags: ${item.tags.joinToString()}",
                    style = androidx.compose.material3.MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}
