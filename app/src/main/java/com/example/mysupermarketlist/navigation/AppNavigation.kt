package com.example.mysupermarketlist.navigation

import android.content.Intent
import android.net.Uri
import com.example.mysupermarketlist.ui.screens.SupermarketListScreen
import com.example.mysupermarketlist.ui.screens.MainScreen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mysupermarketlist.Screen
import com.example.mysupermarketlist.data.local.ContactsDatabaseHelper
import com.example.mysupermarketlist.data.local.ListDatabaseHelper
import com.example.mysupermarketlist.data.local.SupermarketDatabaseHelper
import com.example.mysupermarketlist.data.local.ToDoDatabaseHelper
import com.example.mysupermarketlist.data.repository.ContactsRepository
import com.example.mysupermarketlist.data.repository.FoodRecipesRepository
import com.example.mysupermarketlist.data.repository.LinksRepository
import com.example.mysupermarketlist.data.repository.ListRepository
import com.example.mysupermarketlist.data.repository.SupermarketListRepository
import com.example.mysupermarketlist.data.repository.ToDoRepository
import com.example.mysupermarketlist.ui.screens.ContactsScreen
import com.example.mysupermarketlist.ui.screens.FoodDetailScreen
import com.example.mysupermarketlist.ui.screens.FoodScreen
import com.example.mysupermarketlist.ui.screens.LinksScreen
import com.example.mysupermarketlist.ui.screens.ListScreen
import com.example.mysupermarketlist.ui.screens.ToDoScreen
import com.example.mysupermarketlist.viewmodel.ContactsViewModel
import com.example.mysupermarketlist.viewmodel.ContactsViewModelFactory
import com.example.mysupermarketlist.viewmodel.FoodRecipesViewModel
import com.example.mysupermarketlist.viewmodel.FoodViewModelFactory
import com.example.mysupermarketlist.viewmodel.LinksViewModel
import com.example.mysupermarketlist.viewmodel.LinksViewModelFactory
import com.example.mysupermarketlist.viewmodel.ListViewModel
import com.example.mysupermarketlist.viewmodel.ListViewModelFactory
import com.example.mysupermarketlist.viewmodel.SupermarketListViewModel
import com.example.mysupermarketlist.viewmodel.SupermarketViewModelFactory
import com.example.mysupermarketlist.viewmodel.ToDoViewModel
import com.example.mysupermarketlist.viewmodel.ToDoViewModelFactory

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current

    val dbHelper = remember { SupermarketDatabaseHelper(context) }
    val repository = remember { SupermarketListRepository(dbHelper) }
    val factory = remember { SupermarketViewModelFactory(repository) }

    val toDoDbHelper = remember { ToDoDatabaseHelper(context) }
    val toDoRepository = remember { ToDoRepository(toDoDbHelper) }
    val toDoFactory = remember { ToDoViewModelFactory(toDoRepository) }

    val contactsDbHelper = remember { ContactsDatabaseHelper(context) }
    val contactsRepository = remember { ContactsRepository(contactsDbHelper) }
    val contactsFactory = remember { ContactsViewModelFactory(contactsRepository) }

    val listDbHelper = remember { ListDatabaseHelper(context) }
    val listRepository = remember { ListRepository(listDbHelper) }
    val listFactory = remember { ListViewModelFactory(listRepository) }

    NavHost(navController = navController, startDestination = "main") {

        composable(Screen.Main.route) {
            MainScreen(
                onFoodClick = { navController.navigate(Screen.Food.route) },
                onSupermarketClick = { navController.navigate(Screen.Supermarket.route) },
                onToDoClick = { navController.navigate(Screen.ToDo.route) },
                onLinkClick = { navController.navigate(Screen.Links.route) },
                onContactsClick = { navController.navigate(Screen.Contacts.route) },
                onListClick = { navController.navigate(Screen.List.route) }
            )
        }

        composable(Screen.Supermarket.route) {
            val viewModel: SupermarketListViewModel = viewModel(factory = factory)

            SupermarketListScreen(viewModel)
        }

        composable(Screen.Food.route) {
            val context = LocalContext.current
            val repo = remember { FoodRecipesRepository(context) }
            val viewModel: FoodRecipesViewModel = viewModel(
                factory = FoodViewModelFactory(repo)
            )

            FoodScreen(viewModel) { recipeTitle ->
                navController.navigate(Screen.FoodDetail.createRoute(recipeTitle))
            }
        }

        composable(route = "food_detail/{title}") { backStackEntry ->
            val title = backStackEntry.arguments?.getString("title")

            val context = LocalContext.current
            val repo = remember { FoodRecipesRepository(context) }
            val viewModel: FoodRecipesViewModel = viewModel(
                factory = FoodViewModelFactory(repo)
            )

            val recipe = viewModel.recipes.find { it.title == title }

            recipe?.let { selectedRecipe ->
                FoodDetailScreen(
                    recipe = selectedRecipe,
                    viewModel = viewModel
                )
            }
        }

        composable(Screen.ToDo.route) {
            val viewModel: ToDoViewModel = viewModel(factory = toDoFactory)

            ToDoScreen(viewModel)
        }

        composable(Screen.Links.route) {
            val context = LocalContext.current
            val repo = remember { LinksRepository(context) }
            val viewModel: LinksViewModel = viewModel(
                factory = LinksViewModelFactory(repo)
            )

            LinksScreen(viewModel) { linkUrl ->
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(linkUrl))
                if (intent.resolveActivity(context.packageManager) != null) {
                    context.startActivity(intent)
                }
            }
        }

        composable(Screen.Contacts.route) {
            val viewModel: ContactsViewModel = viewModel(factory = contactsFactory)

            ContactsScreen(viewModel)
        }

        composable(Screen.List.route) {

            val viewModel: ListViewModel = viewModel(factory = listFactory)
            val lists by viewModel.lists.collectAsState()

            ListScreen(
                lists = lists,
                onToggle = { viewModel.toggleItem(it) },
                onAddList = { title ->
                    viewModel.addList(title) },
                onAddItemToList = { title, id ->
                    viewModel.addItem(id, title)
                },
                onDelete = { viewModel.deleteItem(it) },
                onEdit = { id, title ->
                    viewModel.renameList(id, title)
                }
            )
        }
    }
}