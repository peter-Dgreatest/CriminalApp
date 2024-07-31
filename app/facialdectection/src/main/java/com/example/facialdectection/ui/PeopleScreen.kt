package com.example.facialdectection.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.facialdectection.presentation.PeopleViewModel
import com.example.facialdectection.presentation.PersonPresentationModel
import org.koin.androidx.compose.koinViewModel


val BASE_URL: String = ""

@Composable
fun PeopleScreen(
    showMessage: (String) -> Unit) {
    val viewModel: PeopleViewModel = koinViewModel()
    val uiState = viewModel.viewState.collectAsState()
    val message = uiState.value.message
    if (message.isNotEmpty()) {
        showMessage(message)
        viewModel.clearMessage("")
    }
    val refreshing by viewModel.isRefreshing
//    val pullRefreshState = rememberPullRefreshState(refreshing, { viewModel.refresh() })
    Box(
        Modifier
            .fillMaxSize()
    ) {
        PeopleComposable(
            uiState.value.people,
            viewModel
        )
    }

}

@Composable
fun PeopleComposable(
    stats: List<PersonPresentationModel>,
    viewModel: PeopleViewModel
) {
    var isVisible by remember {
        mutableStateOf(true)
    }

    var iconState by remember {
        mutableStateOf(Icons.Rounded.KeyboardArrowDown)
    }

    Box(
        modifier = Modifier
            .fillMaxHeight()
            .padding(top = 10.dp)
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
                .background(color = MaterialTheme.colorScheme.inverseOnSurface)
                .animateContentSize()
        ) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .animateContentSize()
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.secondary)
                        .clickable {
                            isVisible = !isVisible
                            iconState = if (isVisible) {
                                Icons.Rounded.KeyboardArrowUp
                            } else {
                                Icons.Rounded.KeyboardArrowDown
                            }
                        }
                ) {
                    Icon(
                        modifier = Modifier.size(25.dp),
                        imageVector = iconState,
                        contentDescription = "People",
                        tint = MaterialTheme.colorScheme.onSecondary
                    )
                }
                Spacer(modifier = Modifier.width(20.dp))
                Text(
                    text = "People",
                    fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 10.dp)
                )
            }

            Spacer(
                modifier = Modifier
                    .height(1.dp)
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colorScheme.secondaryContainer)
            )

            if (isVisible) {
                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(
                            RoundedCornerShape(
                                topStart = 25.dp,
                                topEnd = 25.dp
                            )
                        )
                        .background(
                            MaterialTheme.colorScheme.background
                        )
                ) {
                    val boxWidthConstraintsScope = this
                    boxWidthConstraintsScope.maxWidth / 4

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Spacer(modifier = Modifier.height(16.dp))
                        val textState = remember { mutableStateOf(TextFieldValue("")) }

                        OutlinedTextField(
                            value = textState.value,
                            onValueChange = { textState.value = it },
                            label = { Text("Filter") },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Text,
                                imeAction = ImeAction.Next
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp)
                        )

                        val searchedText = textState.value.text
                        PersonComposable(
                            stats,
                            searchedText,
                            300.dp
                        ) { PeopleSIN ->
                            viewModel.onPersonClick(PeopleSIN)
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun PersonComposable(
    People: List<PersonPresentationModel>,
    searchedText: String,
    height: Dp = 0.dp,
    onClick: (PersonPresentationModel) -> Unit
) {
    val filteredCategories =
        if (searchedText.isNotEmpty()) {
            People.filter {
                it.name.lowercase().contains(searchedText) ||
                        it.name.lowercase().contains(searchedText) ||
                        it.ssin.lowercase().contains(searchedText) ||
                        it.id.lowercase().contains(searchedText)
            }
        } else {
            People
        }

    val listModifier = Modifier
        .padding(16.dp)
    if (height != 0.dp) {
        // listModifier = listModifier.height(height)
    }
    LazyColumn(
        modifier = listModifier
    ) {
        items(filteredCategories) {
            PersonItemView(
                it,
                onClick
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}


@Composable
fun PersonItemView(Person: PersonPresentationModel, onClick: (PersonPresentationModel) -> Unit) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .clickable {
                onClick(Person)
            },
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            val url = "https://$BASE_URL/inventoryApp/rest/People/" + Person.image + ".jpg"
//            KamelImage(
//                resource = asyncPainterResource(url),
//                contentDescription = Person.itemName,
//                modifier = Modifier.size(90.dp),
//                contentScale = ContentScale.Crop
//            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = Person.name,
                    style = MaterialTheme.typography.headlineMedium,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = Person.ssin,
                    style = MaterialTheme.typography.bodyMedium,
                    overflow = TextOverflow.Ellipsis
                )
//                Text(
//                    text = Person.category,
//                    style = androidx.compose.material.MaterialTheme.typography.body2,
//                    overflow = TextOverflow.Ellipsis
//                )

//                Text("Total Items: ${Person.id}")
//                Person.itemPrice.let {
//                    Text("Stock Price: $it")
//                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewPeopleScreen(){
    PeopleScreen(){

    }
}