package com.example.modul_2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.modul_2.ui.theme.Modul_2Theme
import kotlin.random.Random

// MainActivity: простое меню для переключения между заданиями


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Modul_2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TaskMenu(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun TaskMenu(modifier: Modifier = Modifier) {
    var selected by rememberSaveable { mutableIntStateOf(0) }
    val titles = listOf(
        "1-2 Hello", "3 Текст", "4 Кнопка", "5 Инициалы",
        "6 Круги", "7 Контакты", "8 Вода", "10 Корзина"
    )

    Column(modifier = modifier) {
        Row(modifier = Modifier.horizontalScroll(rememberScrollState())) {
            titles.forEachIndexed { index, title ->
                Button(
                    onClick = { selected = index },
                    modifier = Modifier.padding(4.dp)
                ) {
                    Text(title)
                }
            }
        }
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            when (selected) {
                0 -> Hello("Денис")
                1 -> Column {
                    TextVariant1Preview()
                    TextVariant2Preview()
                    TextVariant3Preview()
                }
                2 -> TestButton()
                3 -> TestCont()
                4 -> Column {
                    CircleTopEnd()
                    Spacer(modifier = Modifier.height(16.dp))
                    CircleStretched()
                }
                5 -> Column {
                    ContactColumn(sampleContacts[0])
                    Spacer(modifier = Modifier.height(16.dp))
                    ContactList(sampleContacts)
                }
                6 -> WaterTracker()
                7 -> ShoppingCartScreen()
            }
        }
    }
}


// Задание 1 и 2: функция Hello и макеты предпросмотра

@Composable
fun Hello(name: String? = null) {
    Text(
        text = name ?: "Имя не задано",
        modifier = Modifier
            .fillMaxSize()
            .padding(40.dp)
    )
}

@Preview(
    name = "Портрет",
    showSystemUi = true,
    device = "spec:parent=pixel_5,orientation=portrait"
)
@Preview(
    name = "Горизон",
    showSystemUi = true,
    device = "spec:parent=pixel_5,orientation=landscape"
)
@Preview(
    name = "Круглый",
    showSystemUi = true,
    showBackground = true,
    backgroundColor = 0xFFFFEB3B,
    device = "spec:width=200dp,height=200dp,isRound=true",
)
@Composable
fun HelloPreview() {
    Modul_2Theme {
        Hello("Денис")
    }
}


// Задание 3: текст из ресурсов (R.string.compose_description)

// 1. Зелёный, 16.sp, курсив, по центру
@Preview(name = "Вариант 1", showBackground = true)
@Composable
fun TextVariant1Preview() {
    Modul_2Theme {
        Text(
            text = stringResource(R.string.compose_description),
            color = Color.Green,
            fontSize = 16.sp,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

// 2. Одна строка, в конце многоточие
@Preview(name = "Вариант 2", showBackground = true)
@Composable
fun TextVariant2Preview() {
    Modul_2Theme {
        Text(
            text = stringResource(R.string.compose_description),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

// 3. Отступ первой строки 48.sp, 24.sp, чёрный текст, зелёный фон, подчёркнутый
@Preview(name = "Вариант 3", showBackground = true)
@Composable
fun TextVariant3Preview() {
    Modul_2Theme {
        Text(
            text = stringResource(R.string.compose_description),
            color = Color.Black,
            fontSize = 24.sp,
            textDecoration = TextDecoration.Underline,
            style = TextStyle(textIndent = TextIndent(firstLine = 48.sp)),
            modifier = Modifier.background(Color.Green)
        )
    }
}


// Задание 4: кнопка

@Preview(showBackground = true)
@Composable
fun TestButton() {
    Modul_2Theme {
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(40.dp),
            onClick = {},
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(2.dp, Color.Gray),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.LightGray,
                contentColor = Color.Black
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 4.dp,  // Тень в обычном состоянии
                pressedElevation = 20.dp  // Тень при нажатии
            )
        ) {
            Text("Нажми на меня")
        }
    }
}


// Задание 5: инициалы в круге


@Preview(showBackground = true)
@Composable
fun TestCont() {
    Modul_2Theme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(Color.Gray),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .padding(vertical = 16.dp)
                    .fillMaxHeight()
                    .aspectRatio(1f)
                    .clip(CircleShape)
                    .background(Color.Blue),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "ДА",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// Задание 6: векторное изображение

@Preview(showBackground = true)
@Composable
fun CircleTopEnd() {
    Modul_2Theme {
        Box(
            modifier = Modifier
                .size(width = 240.dp, height = 120.dp)
                .background(Color.Black)
        ) {
            Image(
                painter = painterResource(R.drawable.circle),
                contentDescription = null,
                modifier = Modifier.align(Alignment.TopEnd)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CircleStretched() {
    Modul_2Theme {
        Box(
            modifier = Modifier
                .size(width = 240.dp, height = 120.dp)
                .background(Color.Blue),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.circle),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds,
                colorFilter = ColorFilter.tint(Color(0xFF9C27B0))
            )
        }
    }
}


// Задание 7: Column и Row (контакты)

data class Contact(
    val name: String,
    val patronymic: String,
    val surname: String,
    val phone: String?,
    val address: String
)

val sampleContacts = listOf(
    Contact("Евгений", "Андреевич", "Лукашин", "+7 495 495 95 95", "г. Москва, 3-я улица Строителей, д. 25, кв. 12"),
    Contact("Василий", "Егорович", "Кузякин", null, "Ивановская область, дер. Крутово, д. 4"),
    Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 788 78 78", "Москва, Большая Никитская, д. 43, кв. 290")
)

@Composable
fun ContactColumn(contact: Contact, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text("Имя: ${contact.name}")
        Text("Отчество: ${contact.patronymic}")
        Text("Фамилия: ${contact.surname}")
        Text("Мобильный телефон: ${contact.phone ?: "---"}")
        Text("Адрес: ${contact.address}")
    }
}

@Composable
fun ContactCard(contact: Contact, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Имя: ${contact.name}")
        Text("Отчество: ${contact.patronymic}")
        Text("Фамилия: ${contact.surname}")
        Text("Мобильный телефон: ${contact.phone ?: "---"}")
        Text("Адрес: ${contact.address}")
    }
}

@Composable
fun ContactList(contacts: List<Contact>, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        contacts.forEach { ContactCard(it) }
    }
}

@Composable
fun ContactRow(contact: Contact, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Имя: ${contact.name}", textAlign = TextAlign.Center)
            Text("Отчество: ${contact.patronymic}", textAlign = TextAlign.Center)
            Text("Фамилия: ${contact.surname}", textAlign = TextAlign.Center)
            Text("Мобильный телефон: ${contact.phone ?: "---"}", textAlign = TextAlign.Center)
            Text("Адрес: ${contact.address}", textAlign = TextAlign.Center)
        }
        Image(
            painter = painterResource(android.R.drawable.btn_star_big_on),
            contentDescription = "Избранное"
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ContactColumnPreview() {
    Modul_2Theme { ContactColumn(sampleContacts[0]) }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ListPreview() {
    Modul_2Theme { ContactList(sampleContacts) }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ContactRowPreview() {
    Modul_2Theme { ContactRow(sampleContacts[0], Modifier.padding(8.dp)) }
}


// Задание 8 и 9: трекер воды (тесты лежат в androidTest/WaterTrackerTest.kt)


private val primaryColor = Color(0xFF42639A)
private val secondaryColor = Color(0xFF555E70)
private val buttonTextColor = Color.White

const val DAILY_GOAL_ML = 1500
const val GLASS_ML = 250

@Composable
fun WaterTracker() {
    var waterCount by remember { mutableIntStateOf(0) }
    var daysStreak by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )
        Spacer(modifier = Modifier.height(48.dp))
        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
            onClick = { waterCount += GLASS_ML }
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
            onClick = {
                if (waterCount >= DAILY_GOAL_ML) daysStreak++ else daysStreak = 0
                waterCount = 0
            }
        ) {
            Text(
                text = "Завершить день",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "Дней подряд (1500 мл и больше): $daysStreak",
            fontSize = 18.sp,
            color = secondaryColor
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WaterTrackerPreview() {
    Modul_2Theme { WaterTracker() }
}


// Задание 10: корзина

data class Cart(
    val products: List<Product>
)

data class Product(
    val id: Int,
    val name: String,
    val price: Int
)

private var flag = true

@Composable
fun ShoppingCartScreen() {
    val context = LocalContext.current

    var products by remember {
        mutableStateOf(
            listOf(
                Product(0, "Товар #1", 100),
                Product(1, "Товар #2", 150),
                Product(2, "Товар #3", 56)
            )
        )
    }

    // Сумма считается из списка при каждой композиции, а не накапливается
    val totalSum = products.sumOf { it.price }

    Column {
        for (product in products) {
            Text(text = product.name + " - " + product.price + " рублей")
        }

        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "Товаров на сумму: $totalSum рублей")

        AddProductSection(
            onAdd = {
                products = products + Product(
                    id = products.size,
                    name = "Товар #${products.size + 1}",
                    price = Random.nextInt(0, 100)
                )
                if (products.sumOf { it.price } > 500 && flag) {
                    Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
                    flag = false
                } else {
                    flag = true
                }
            }
        )

        // Кнопка удаления показывается только если в корзине есть товары
        if (products.isNotEmpty()) {
            RemoveProductSection(
                onRemove = { products = products.dropLast(1) }
            )
        }
    }
}

@Composable
fun AddProductSection(
    onAdd: () -> Unit
) {
    Button(onClick = onAdd) {
        Text(text = "Добавить товар")
    }
}

@Composable
fun RemoveProductSection(
    onRemove: () -> Unit
) {
    Button(onClick = onRemove) {
        Text(text = "Удалить товар")
    }
}
