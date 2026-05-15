package com.example.nallanudi

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.LocalTextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import java.util.Locale

class MainActivity : ComponentActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)

        setContent {
            MaterialTheme {
                NallaNudiApp(
                    onSpeak = {
                        speakWord(it)
                    }
                )
            }
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale.US
        }
    }

    private fun speakWord(word: String) {
        tts.speak(word, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}

data class Word(
    val english: String,
    val kannada: String,
    val example: String,
    val subject: String,
    var saved: Boolean = false
)

@Composable
fun NallaNudiApp(
    onSpeak: (String) -> Unit
) {

    var isLoggedIn by remember {
        mutableStateOf(false)
    }

    var username by remember {
        mutableStateOf("")
    }

    if (!isLoggedIn) {

        LoginScreen(
            username = username,

            onUsernameChange = {
                username = it
            },

            onLogin = {
                if (username.isNotEmpty()) {
                    isLoggedIn = true
                }
            }
        )

    } else {

        HomeScreen(
            username = username,
            onSpeak = onSpeak
        )
    }
}

@Composable
fun LoginScreen(
    username: String,
    onUsernameChange: (String) -> Unit,
    onLogin: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF7F1D1D),
                        Color(0xFFDC2626),
                        Color(0xFFFACC15)
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            verticalArrangement = Arrangement.Center,

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "NallaNudi",
                color = Color.White,
                fontSize = 42.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Learn Technical English Through Kannada",
                color = Color.White,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(50.dp))

            OutlinedTextField(

                value = username,

                onValueChange = {
                    onUsernameChange(it)
                },

                label = {
                    Text(
                        "Enter Username",
                        color = Color.White
                    )
                },

                leadingIcon = {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        tint = Color.White
                    )
                },

                textStyle = LocalTextStyle.current.copy(
                    color = Color.White
                ),

                colors = OutlinedTextFieldDefaults.colors(

                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,

                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color.White,

                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.White,

                    cursorColor = Color.White
                ),

                shape = RoundedCornerShape(20.dp),

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    onLogin()
                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black
                ),

                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),

                shape = RoundedCornerShape(20.dp)
            ) {

                Text(
                    text = "ENTER APP",
                    fontSize = 18.sp
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    username: String,
    onSpeak: (String) -> Unit
) {

    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )

    val scope = rememberCoroutineScope()

    var searchText by remember {
        mutableStateOf("")
    }

    var selectedSubject by remember {
        mutableStateOf("All")
    }

    var showSavedOnly by remember {
        mutableStateOf(false)
    }

    val words = remember {

        mutableStateListOf(

            // SCIENCE

            Word("Gravity", "Gurutvakarshane", "Earth pulls objects", "Science"),
            Word("Atom", "Anu", "Atoms form matter", "Science"),
            Word("Force", "Bala", "Force pushes objects", "Science"),
            Word("Energy", "Shakti", "Energy gives power", "Science"),
            Word("Cell", "Koshika", "Cells build organisms", "Science"),
            Word("Light", "Belaku", "Light travels fast", "Science"),
            Word("Heat", "Ushna", "Heat increases temperature", "Science"),
            Word("Magnet", "Ayaskanta", "Magnets attract iron", "Science"),
            Word("Electricity", "Vidyut", "Electricity powers homes", "Science"),
            Word("Matter", "Padartha", "Matter occupies space", "Science"),
            Word("Water", "Neeru", "Water is essential", "Science"),
            Word("Air", "Gaali", "Air contains oxygen", "Science"),
            Word("Oxygen", "Amlajanaka", "Oxygen supports life", "Science"),
            Word("Planet", "Graha", "Earth is a planet", "Science"),
            Word("Solar", "Soura", "Solar energy from sun", "Science"),
            Word("Moon", "Chandra", "Moon orbits earth", "Science"),
            Word("Sun", "Surya", "Sun gives light", "Science"),
            Word("Battery", "Battery", "Battery stores power", "Science"),
            Word("Machine", "Yantra", "Machines reduce effort", "Science"),
            Word("Sound", "Dhwani", "Sound travels in waves", "Science"),

            // MATH

            Word("Equation", "Samikarana", "2x + 2 = 4", "Math"),
            Word("Triangle", "Tribhuj", "Triangle has 3 sides", "Math"),
            Word("Square", "Chaturasra", "Square has equal sides", "Math"),
            Word("Circle", "Vrutta", "Circle is round", "Math"),
            Word("Addition", "Koodike", "2 + 2 = 4", "Math"),
            Word("Subtraction", "Kalike", "5 - 2 = 3", "Math"),
            Word("Multiplication", "Gunakara", "3 x 3 = 9", "Math"),
            Word("Division", "Bhagakara", "10 / 2 = 5", "Math"),
            Word("Percentage", "Shekada", "50 percent means half", "Math"),
            Word("Fraction", "Bhinnanka", "1/2 is fraction", "Math"),
            Word("Average", "Sarasa", "Average of marks", "Math"),
            Word("Number", "Sankhye", "Numbers are useful", "Math"),
            Word("Angle", "Kona", "Angle measured in degrees", "Math"),
            Word("Graph", "Alekhana", "Graphs show data", "Math"),
            Word("Ratio", "Anupatha", "Ratio compares values", "Math"),
            Word("Algebra", "Beejaganitha", "Algebra uses variables", "Math"),
            Word("Decimal", "Dashamsha", "0.5 is decimal", "Math"),
            Word("Formula", "Soothra", "Math uses formulas", "Math"),
            Word("Area", "Vistirna", "Area measures surface", "Math"),
            Word("Volume", "Parimana", "Volume measures space", "Math"),

            // COMMERCE

            Word("Profit", "Labha", "Profit is business gain", "Commerce"),
            Word("Loss", "Nastta", "Loss reduces income", "Commerce"),
            Word("Revenue", "Adaya", "Revenue means earnings", "Commerce"),
            Word("Business", "Vyavahara", "Business sells products", "Commerce"),
            Word("Market", "Marukatte", "Markets sell goods", "Commerce"),
            Word("Economics", "Arthashastra", "Economics studies money", "Commerce"),
            Word("Bank", "Bank", "Banks store money", "Commerce"),
            Word("Money", "Hana", "Money buys goods", "Commerce"),
            Word("Trade", "Vyapara", "Trade exchanges goods", "Commerce"),
            Word("Salary", "Sambala", "Salary paid monthly", "Commerce"),
            Word("Tax", "Terige", "Tax paid to government", "Commerce"),
            Word("Income", "Adaya", "Income is earnings", "Commerce"),
            Word("Budget", "Andaju", "Budget controls spending", "Commerce"),
            Word("Loan", "Saalu", "Loans borrowed from banks", "Commerce"),
            Word("Share", "Hanchike", "Shares in companies", "Commerce"),
            Word("Stock", "Stock", "Stocks traded daily", "Commerce"),
            Word("Insurance", "Vime", "Insurance gives protection", "Commerce"),
            Word("Export", "Rafthu", "Export sells abroad", "Commerce"),
            Word("Import", "Amadhu", "Import buys abroad", "Commerce"),
            Word("Customer", "Graahaka", "Customers buy goods", "Commerce")
        )
    }

    val filteredWords = words.filter {

        (it.english.contains(searchText, true)
                || it.kannada.contains(searchText, true))

                &&

                (selectedSubject == "All"
                        || it.subject == selectedSubject)

                &&

                (!showSavedOnly || it.saved)
    }

    ModalNavigationDrawer(

        drawerState = drawerState,

        drawerContent = {

            ModalDrawerSheet {

                Spacer(modifier = Modifier.height(20.dp))

                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .clip(CircleShape)
                            .background(Color.Red),

                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = username.first().toString(),
                            color = Color.White,
                            fontSize = 40.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = username,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )

                    Text(
                        text = "NallaNudi Learner"
                    )
                }

                HorizontalDivider()

                NavigationDrawerItem(
                    label = { Text("Home") },
                    selected = false,
                    onClick = { },
                    icon = {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = null
                        )
                    }
                )

                NavigationDrawerItem(
                    label = { Text("About App") },
                    selected = false,
                    onClick = { },
                    icon = {
                        Icon(
                            Icons.Default.Info,
                            contentDescription = null
                        )
                    }
                )

                NavigationDrawerItem(
                    label = { Text("How To Use") },
                    selected = false,
                    onClick = { },
                    icon = {
                        Icon(
                            Icons.Default.MenuBook,
                            contentDescription = null
                        )
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Purpose",
                    modifier = Modifier.padding(start = 20.dp),
                    fontWeight = FontWeight.Bold,
                    color = Color.Red
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text =
                        "NallaNudi helps rural students learn technical English through Kannada in offline mode.",
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
        }
    ) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF7F1D1D),
                            Color(0xFFB91C1C),
                            Color(0xFFFACC15)
                        )
                    )
                )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement =
                        Arrangement.SpaceBetween,
                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    IconButton(
                        onClick = {
                            scope.launch {
                                drawerState.open()
                            }
                        }
                    ) {

                        Icon(
                            Icons.Default.Menu,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }

                    Text(
                        text = "NallaNudi",
                        color = Color.White,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        tint = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Learn Technical English Through Kannada",
                    color = Color.White,
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF991B1B)
                    ),
                    shape = RoundedCornerShape(22.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = "Word Of The Day",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Gravity",
                            color = Color.Yellow,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Gurutvakarshane",
                            color = Color.White,
                            fontSize = 20.sp
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Earth pulls objects towards it",
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(

                    value = searchText,

                    onValueChange = {
                        searchText = it
                    },

                    modifier = Modifier.fillMaxWidth(),

                    label = {
                        Text(
                            "Search English / Kannada Word",
                            color = Color.White
                        )
                    },

                    leadingIcon = {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = null,
                            tint = Color.White
                        )
                    },

                    textStyle = LocalTextStyle.current.copy(
                        color = Color.White
                    ),

                    colors = OutlinedTextFieldDefaults.colors(

                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,

                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = Color.White,

                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.White,

                        cursorColor = Color.White
                    ),

                    shape = RoundedCornerShape(20.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    listOf(
                        "All",
                        "Science",
                        "Math",
                        "Commerce"
                    ).forEach { subject ->

                        Button(

                            onClick = {
                                selectedSubject = subject
                            },

                            modifier = Modifier.weight(1f),

                            colors = ButtonDefaults.buttonColors(

                                containerColor =
                                    if (selectedSubject == subject)
                                        Color.Red
                                    else
                                        Color.DarkGray
                            ),

                            shape = RoundedCornerShape(18.dp)

                        ) {

                            Text(
                                text = subject,
                                maxLines = 1
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement =
                        Arrangement.SpaceBetween
                ) {

                    Text(
                        text = "Saved Words",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )

                    Switch(
                        checked = showSavedOnly,
                        onCheckedChange = {
                            showSavedOnly = it
                        }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn {

                    items(filteredWords) { word ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),

                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFF991B1B)
                            ),

                            shape = RoundedCornerShape(22.dp)
                        ) {

                            Column(
                                modifier = Modifier.padding(18.dp)
                            ) {

                                Row(
                                    modifier = Modifier.fillMaxWidth(),

                                    horizontalArrangement =
                                        Arrangement.SpaceBetween
                                ) {

                                    Column {

                                        Text(
                                            text = word.english,
                                            color = Color.Yellow,
                                            fontSize = 24.sp,
                                            fontWeight = FontWeight.Bold
                                        )

                                        Spacer(
                                            modifier = Modifier.height(4.dp)
                                        )

                                        Text(
                                            text = word.kannada,
                                            color = Color.White,
                                            fontSize = 18.sp
                                        )
                                    }

                                    Row {

                                        Icon(
                                            Icons.Default.VolumeUp,
                                            contentDescription = null,

                                            tint = Color.White,

                                            modifier = Modifier
                                                .size(30.dp)
                                                .clickable {
                                                    onSpeak(word.english)
                                                }
                                        )

                                        Spacer(
                                            modifier = Modifier.width(14.dp)
                                        )

                                        Icon(
                                            Icons.Default.Favorite,
                                            contentDescription = null,

                                            tint =
                                                if (word.saved)
                                                    Color.Red
                                                else
                                                    Color.White,

                                            modifier = Modifier
                                                .size(30.dp)
                                                .clickable {

                                                    val index =
                                                        words.indexOf(word)

                                                    words[index] =
                                                        word.copy(
                                                            saved =
                                                                !word.saved
                                                        )
                                                }
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(
                                    text = word.example,
                                    color = Color.White,
                                    fontSize = 15.sp
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                Box(
                                    modifier = Modifier
                                        .clip(
                                            RoundedCornerShape(50.dp)
                                        )
                                        .background(Color.Black)
                                        .padding(
                                            horizontal = 16.dp,
                                            vertical = 8.dp
                                        )
                                ) {

                                    Text(
                                        text = word.subject,
                                        color = Color.Yellow
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}