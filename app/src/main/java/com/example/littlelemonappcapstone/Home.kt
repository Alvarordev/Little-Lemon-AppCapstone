package com.example.littlelemonappcapstone

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import coil3.compose.AsyncImage
import com.example.littlelemonappcapstone.ui.theme.dark
import com.example.littlelemonappcapstone.ui.theme.gray
import com.example.littlelemonappcapstone.ui.theme.green
import com.example.littlelemonappcapstone.ui.theme.yellow

@Composable
fun Home(onProfileClick: () -> Unit, database: AppDatabase) {

    val databaseMenuItems by database.menuItemDao().getAllMenuItems().observeAsState(emptyList())

    var searchPhrase by remember { mutableStateOf("") }

    var selectedCategory by remember { mutableStateOf("") }

    val filteredMenuItems = if (searchPhrase.isBlank()) {
        databaseMenuItems
    } else {
        databaseMenuItems.filter {
            it.title.contains(searchPhrase, ignoreCase = true)
        }
    }

    val filteredByCategory = if (selectedCategory.isBlank()) {
        filteredMenuItems
    } else {
        filteredMenuItems.filter { it.category == selectedCategory }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        Header(onProfileClick)
        UpperPanel(
            searchPhrase = searchPhrase,
            onSearchPhraseChange = { searchPhrase = it }
        )
        LowerPanel(menuItems = filteredByCategory, onCategorySelected = {
            category ->
            selectedCategory = if (selectedCategory == category) {
                "" // Deselect if already selected
            } else {
                category // Select the new category
            }
        })
    }
}

@Composable
fun Header(onProfileClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {

        Spacer(modifier = Modifier.weight(1f))

        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "Little Lemon Logo",
            modifier = Modifier
                .size(height = 50.dp, width = 150.dp)
        )

        Image(
            painter = painterResource(R.drawable.profile),
            contentDescription = "Profile Icon",
            modifier = Modifier
                .size(40.dp)
                .padding(start = 30.dp)
                .weight(1f)
                .clip(RoundedCornerShape(50.dp))
                .clickable(
                    onClick = {
                        onProfileClick()
                    }
                )
        )

    }
}

@Composable
fun UpperPanel(searchPhrase: String, onSearchPhraseChange: (String) -> Unit) {
    Column(
        modifier = Modifier
            .background(color = green)
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 16.dp)
    ) {
        Text(
            text = "Little Lemon",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = yellow
        )


        Row {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Chicago",
                    fontSize = 24.sp,
                    color = gray
                )

                Spacer(modifier = Modifier.size(20.dp))

                Text(
                    text = "We are a family owned Mediterranean restaurant, focused on traditional recipes served with a modern twist.",
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 18.sp,
                    color = gray,
                    modifier = Modifier
                        .padding(bottom = 28.dp, end = 20.dp)
                )
            }

            Image(
                painter = painterResource(id = R.drawable.hero_image),
                contentDescription = "Upper Panel Image",
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .size(150.dp),
                contentScale = ContentScale.Crop
            )
        }
        TextField(
            value = searchPhrase,
            onValueChange = onSearchPhraseChange,
            placeholder = { Text(text = "Enter Search Phrase") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
                .clip(shape = RoundedCornerShape(10.dp)),
            leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = "") }
        )
    }
}

@Composable
fun LowerPanel(menuItems: List<MenuItemRoom>, onCategorySelected: (String) -> Unit) {

    val categories = menuItems.map {
        it.category
    }.toSet().toList()

    Column(
        modifier = Modifier
            .padding(horizontal = 20.dp, vertical = 40.dp)
    ) {
        CategoryFilters(categories, onCategorySelected)

        LazyColumn {
            itemsIndexed(menuItems) { index, item ->
                MenuItem(item = item)

                if (index < menuItems.size - 1) {
                    HorizontalDivider(
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 8.dp
                        ), color = gray
                    )
                }
            }
        }
    }

}

@Composable
fun CategoryFilters(categories: List<String>, onCategorySelected: (String) -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text(
            text = "ORDER FOR DELIVERY!",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            categories.forEach { category ->
                Button(
                    onClick = {
                        onCategorySelected(category)
                    },
                    colors = ButtonDefaults.buttonColors(gray)
                ) {
                    Text(text = category, color = dark, fontWeight = FontWeight.Bold)
                }
            }
        }

        HorizontalDivider(
            modifier = Modifier.padding(top = 10.dp, bottom = 5.dp),
            color = Color.LightGray
        )
    }
}

@Composable
fun MenuItem(item: MenuItemRoom) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = item.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)

            Text(text = item.description, color = Color.Gray)

            Text(text = "$${item.price}")
        }

        AsyncImage(
            model = item.image,
            contentDescription = item.title,
            modifier = Modifier
                .size(100.dp)
                .clip(RoundedCornerShape(10.dp)),
            contentScale = ContentScale.Crop
        )

    }
}
