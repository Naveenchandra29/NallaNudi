package com.example.kutirakushala

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            KutiraKushalaApp()
        }
    }
}

data class Product(
    val name: String,
    val category: String,
    val price: String,
    val capacity: String,
    val image: Int
)

@Composable
fun KutiraKushalaApp() {

    val context = LocalContext.current

    var isLoggedIn by remember { mutableStateOf(false) }

    var username by remember { mutableStateOf("") }

    var searchCategory by remember { mutableStateOf("") }

    var readyOrders by remember { mutableStateOf(true) }

    val products = listOf(

        Product(
            "Handmade Basket",
            "Craft",
            "₹120 / piece",
            "500 baskets/day",
            R.drawable.basket
        ),

        Product(
            "Agarbatti Pack",
            "Daily Use",
            "₹80 / box",
            "1000 boxes/day",
            R.drawable.agarbatti
        ),

        Product(
            "Homemade Papad",
            "Food",
            "₹150 / kg",
            "200 kg/week",
            R.drawable.papad
        ),

        Product(
            "Bamboo Storage Box",
            "Craft",
            "₹350 / unit",
            "50 units/week",
            R.drawable.bamboo_box
        ),

        Product(
            "Traditional Pickles",
            "Food",
            "₹200 / jar",
            "120 jars/week",
            R.drawable.pickles
        )
    )

    val filteredProducts =
        if (searchCategory.isEmpty())
            products
        else
            products.filter {
                it.category.contains(
                    searchCategory,
                    ignoreCase = true
                )
            }

    /*
    LOGIN SCREEN
     */

    if (!isLoggedIn) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFF8E1))
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "🏡 Kutira-Kushala",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4E342E)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Micro-Factory Showcase",
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(35.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(24.dp)
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Entrepreneur Login",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF5D4037)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    OutlinedTextField(
                        value = username,
                        onValueChange = {
                            username = it
                        },
                        label = {
                            Text("Enter Your Name")
                        },
                        textStyle = TextStyle(
                            color = Color.Black
                        ),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black,
                            focusedLabelColor = Color.Black,
                            unfocusedLabelColor = Color.DarkGray,
                            cursorColor = Color.Black
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {

                            if (username.isNotEmpty()) {

                                isLoggedIn = true

                                Toast.makeText(
                                    context,
                                    "Welcome $username",
                                    Toast.LENGTH_SHORT
                                ).show()

                            } else {

                                Toast.makeText(
                                    context,
                                    "Enter Your Name",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF6D4C41)
                        )
                    ) {

                        Text(
                            text = "ENTER MARKETPLACE",
                            color = Color.White
                        )
                    }
                }
            }
        }

    } else {

        /*
        MAIN APP
         */

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFF8E1))
                .padding(16.dp)
        ) {

            item {

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "🏡 Kutira-Kushala",
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4E342E)
                )

                Text(
                    text = "Welcome $username",
                    color = Color.DarkGray
                )

                Spacer(modifier = Modifier.height(20.dp))

                /*
                BUSINESS PROFILE
                 */

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {

                        Text(
                            text = "👩‍🍳 Business Profile",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF5D4037)
                        )

                        Spacer(modifier = Modifier.height(15.dp))

                        Image(
                            painter = painterResource(
                                id = R.drawable.family_team
                            ),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp)
                                .clip(RoundedCornerShape(20.dp)),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.height(15.dp))

                        Text(
                            text = "Family Team: Lakshmi Cottage Industries",
                            color = Color.Black
                        )

                        Text(
                            text = "Skill Area: Handmade Crafts & Food",
                            color = Color.Black
                        )

                        Text(
                            text = "Location: Mandya, Karnataka",
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text =
                                "Women-led rural manufacturing business.",
                            color = Color(0xFF6D4C41),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                /*
                MANUFACTURING AREA
                 */

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {

                        Text(
                            text = "🏭 Manufacturing Area",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF5D4037)
                        )

                        Spacer(modifier = Modifier.height(15.dp))

                        Image(
                            painter = painterResource(
                                id = R.drawable.manufacturing_area
                            ),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp)
                                .clip(RoundedCornerShape(20.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                /*
                SEARCH
                 */

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {

                        Text(
                            text = "🔍 Search Category",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF5D4037)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            value = searchCategory,
                            onValueChange = {
                                searchCategory = it
                            },
                            label = {
                                Text("Food / Craft / Daily Use")
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                /*
                CAPACITY
                 */

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFEFEBE9)
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {

                        Text(
                            text = "📦 Capacity Meter",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF5D4037)
                        )

                        Spacer(modifier = Modifier.height(15.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Switch(
                                checked = readyOrders,
                                onCheckedChange = {
                                    readyOrders = it
                                }
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Text(
                                text =
                                    if (readyOrders)
                                        "Ready for 200 Orders This Week"
                                    else
                                        "Currently Not Accepting Orders",
                                color = Color.Black
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                /*
                PRODUCTS
                 */

                Text(
                    text = "🛍 Product Catalog",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4E342E)
                )

                Spacer(modifier = Modifier.height(15.dp))

                filteredProducts.forEach { product ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        shape = RoundedCornerShape(24.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {

                            Image(
                                painter = painterResource(
                                    id = product.image
                                ),
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(220.dp)
                                    .clip(RoundedCornerShape(20.dp)),
                                contentScale = ContentScale.Crop
                            )

                            Spacer(modifier = Modifier.height(15.dp))

                            Text(
                                text = product.name,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF4E342E)
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text =
                                    "Category: ${product.category}",
                                color = Color.Black
                            )

                            Text(
                                text =
                                    "Wholesale Price: ${product.price}",
                                color = Color.Black
                            )

                            Text(
                                text =
                                    "Capacity: ${product.capacity}",
                                color = Color.Black
                            )

                            Spacer(modifier = Modifier.height(15.dp))

                            Button(
                                onClick = {

                                    val intent =
                                        Intent(Intent.ACTION_DIAL)

                                    intent.data =
                                        Uri.parse("tel:9876543210")

                                    context.startActivity(intent)

                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF6D4C41)
                                )
                            ) {

                                Text(
                                    text = "📞 CONNECT BUYER",
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))

                /*
                IMPACT GOALS
                 */

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFD7CCC8)
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {

                        Text(
                            text = "🌱 Impact Goals",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF4E342E)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text =
                                "• Strengthens rural industrialization",
                            color = Color.Black
                        )

                        Text(
                            text =
                                "• Empowers women-led businesses",
                            color = Color.Black
                        )

                        Text(
                            text =
                                "• Encourages self-reliant local production",
                            color = Color.Black
                        )

                        Text(
                            text =
                                "• Builds trust with bulk buyers",
                            color = Color.Black
                        )
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}