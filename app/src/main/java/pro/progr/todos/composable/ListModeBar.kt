package pro.progr.todos.composable

import androidx.compose.ui.res.stringResource
import pro.progr.todos.R
import androidx.compose.material.DrawerState
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import pro.progr.todos.CardsListViewModel
import pro.progr.todos.TagsViewModel
import pro.progr.lists.ListSelector
import pro.progr.lists.ListsViewModel

@OptIn(ExperimentalCoroutinesApi::class)
@Composable
fun ListModeBar(navController : NavHostController,
                viewModel: ListsViewModel,
                tagsViewModel: TagsViewModel,
                cardsListViewModel: CardsListViewModel,
                drawerState: DrawerState,
                hasOwlNotification: Boolean = false) {
    val coroutineScope = rememberCoroutineScope()

    TopAppBar(
        title = { ListSelector(viewModel = viewModel) },
        navigationIcon = {
            IconButton(onClick = {
                coroutineScope.launch {
                    drawerState.open()
                }
            }) {
                Box {
                    Icon(
                        painter = painterResource(id = pro.progr.todos.R.drawable.ic_sunduk_icon),
                        tint = Color.Unspecified,
                        contentDescription = stringResource(if (hasOwlNotification) R.string.diamond_path_notification else R.string.diamond_path)
                    )
                    if (hasOwlNotification) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .size(9.dp)
                                .background(Color(0xffd32f2f), CircleShape)
                        )
                    }
                }

            }
        },
        actions = {

            TextButton(onClick = { tagsViewModel.showTagsSheet.value = !tagsViewModel.showTagsSheet.value }) {
                Text(text= if (cardsListViewModel.selectedTag.value == null) "#"
                                else "#${cardsListViewModel.selectedTag.value?.title}",
                    color = MaterialTheme.colors.onSurface)
            }

            IconButton(onClick = { navController.navigate("calendar") }) {
                Icon(Icons.Filled.DateRange, contentDescription = null)
            }
        },
        backgroundColor = Color.Transparent,
        elevation = 0.dp
    )
}
