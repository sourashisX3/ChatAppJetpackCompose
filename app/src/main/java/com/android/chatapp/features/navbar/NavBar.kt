package com.android.chatapp.features.navbar

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.android.chatapp.R
import com.android.chatapp.core.designsystem.RetroBottomBar
import com.android.chatapp.core.designsystem.RetroNavItem
import com.android.chatapp.core.designsystem.RetroTheme

data class NavItem(
    val route: String,
    val title: String,
    val iconRes: Int,
    val selectedIconRes: Int,
    val matchRoutes: List<String> = listOf(route),
)

@Composable
fun AppNavBar(
    modifier: Modifier = Modifier,
    currentRoute: String,
    onNavigate: (route: String) -> Unit,
    navItems: List<NavItem>,
) {
    RetroBottomBar(
        modifier = modifier,
        items = navItems.map { item ->
            RetroNavItem(
                route = item.route,
                label = item.title,
                icon = painterResource(item.iconRes),
                selectedIcon = painterResource(item.selectedIconRes),
                matchRoutes = item.matchRoutes,
            )
        },
        currentRoute = currentRoute,
        onNavigate = onNavigate,
    )
}

@Preview(showBackground = true)
@Composable
fun AppNavBarPreview() {
    RetroTheme {
        AppNavBar(
            currentRoute = "home",
            onNavigate = {},
            navItems = listOf(
                NavItem("home", "Home", R.drawable.home_ic, R.drawable.home_filled_ic),
                NavItem("new_chat", "New", R.drawable.add_chat_ic, R.drawable.add_chat_filled_ic),
                NavItem("profile", "Profile", R.drawable.profile_ic, R.drawable.profile_filled_ic),
            ),
        )
    }
}
