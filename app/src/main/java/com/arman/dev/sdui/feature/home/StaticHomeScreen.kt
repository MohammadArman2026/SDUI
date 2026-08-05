package com.arman.dev.sdui.feature.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

private val Purple = Color(0xFF4B2EFF)
private val Navy = Color(0xFF002E7A)
private val Green = Color(0xFF2E6148)
private val Surface = Color(0xFFF3F4F8)
private val OnSurface = Color(0xFF111827)
private val Muted = Color(0xFF6B7280)

private data class ImageCard(val title: String, val imageUrl: String)
private data class LoanItem(val title: String, val imageUrl: String)
private data class ServiceItem(val title: String, val imageUrl: String)
private data class ManageItem(val title: String, val imageUrl: String)
private data class TrendItem(val name: String, val brand: String, val imageUrl: String)
private data class PromoSlide(val badge: String, val title: String, val cta: String, val imageUrl: String, val scrim: Color)
private data class NavItem(val label: String, val icon: ImageVector, val selected: Boolean)

/**
 * Hardcoded Compose mirror of [assets/home.json] for Static vs SDUI comparison.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun StaticHomeScreen() {
    val tabs = listOf("All", "Buy used car", "Sell car", "Loans")
    var selectedTab by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }

    val buyCards = listOf(
        ImageCard("All used cars", "https://images.unsplash.com/photo-1492144534655-ae79c964c9d7?auto=format&fit=crop&w=800&q=80"),
        ImageCard("Budget used cars", "https://images.unsplash.com/photo-1503376780353-7e6692767b70?auto=format&fit=crop&w=800&q=80"),
        ImageCard("Premium used cars", "https://images.unsplash.com/photo-1617531653332-bd46c24f2068?auto=format&fit=crop&w=800&q=80"),
    )
    val sellCards = listOf(
        ImageCard("Sell your car", "https://images.unsplash.com/photo-1449965408869-eaa3f722e40d?auto=format&fit=crop&w=800&q=80"),
        ImageCard("Check car valuation", "https://images.unsplash.com/photo-1549317661-bd32c8ce0db2?auto=format&fit=crop&w=800&q=80"),
        ImageCard("Scrap your car", "https://images.unsplash.com/photo-1486006920555-c77dcf18193c?auto=format&fit=crop&w=800&q=80"),
    )
    val loans = listOf(
        LoanItem("Used car loan", "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?auto=format&fit=crop&w=400&q=80"),
        LoanItem("Loan against car", "https://images.unsplash.com/photo-1494976388531-d1058494cdd8?auto=format&fit=crop&w=400&q=80"),
        LoanItem("Personal loan", "https://images.unsplash.com/photo-1606664515524-ed2f786a0bd6?auto=format&fit=crop&w=400&q=80"),
    )
    val services = listOf(
        ServiceItem("New car PDI", "https://images.unsplash.com/photo-1486262715619-67b85e0b08d3?auto=format&fit=crop&w=600&q=80"),
        ServiceItem("Used car check", "https://images.unsplash.com/photo-1487754180451-c456f719a1fc?auto=format&fit=crop&w=600&q=80"),
        ServiceItem("Vehicle history", "https://images.unsplash.com/photo-1511919884226-fd3cad34687c?auto=format&fit=crop&w=600&q=80"),
        ServiceItem("Odometer", "https://images.unsplash.com/photo-1441148345475-f00a2e26c7e2?auto=format&fit=crop&w=600&q=80"),
    )
    val manageItems = listOf(
        ManageItem("Pay challan", "https://images.unsplash.com/photo-1449965408869-eaa3f722e40d?auto=format&fit=crop&w=500&q=80"),
        ManageItem("Recharge FASTag", "https://images.unsplash.com/photo-1502877338535-766e1452684a?auto=format&fit=crop&w=500&q=80"),
        ManageItem("Get insurance", "https://images.unsplash.com/photo-1494976388531-d1058494cdd8?auto=format&fit=crop&w=500&q=80"),
        ManageItem("Cash against car", "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?auto=format&fit=crop&w=500&q=80"),
    )
    val trending = listOf(
        TrendItem("Seltos", "Kia", "https://images.unsplash.com/photo-1606664515524-ed2f786a0bd6?auto=format&fit=crop&w=700&q=80"),
        TrendItem("Creta", "Hyundai", "https://images.unsplash.com/photo-1549317661-bd32c8ce0db2?auto=format&fit=crop&w=700&q=80"),
        TrendItem("XUV700", "Mahindra", "https://images.unsplash.com/photo-1519641471654-76ce0107ad1b?auto=format&fit=crop&w=700&q=80"),
    )
    val promos = listOf(
        PromoSlide(
            badge = "30 DAY RETURN GUARANTEE",
            title = "We take it back as easily as we deliver it",
            cta = "Know more",
            imageUrl = "https://images.unsplash.com/photo-1503376780353-7e6692767b70?auto=format&fit=crop&w=1200&q=80",
            scrim = Color(0xB35E35B1),
        ),
        PromoSlide(
            badge = "CRASHFREE INDIA",
            title = "Control. Judgment. Patience.",
            cta = "Explore now",
            imageUrl = "https://images.unsplash.com/photo-1492144534655-ae79c964c9d7?auto=format&fit=crop&w=1200&q=80",
            scrim = Color(0xB34527A0),
        ),
    )
    val navItems = listOf(
        NavItem("Home", Icons.Default.Home, true),
        NavItem("Activity", Icons.Default.Info, false),
        NavItem("My Garage", Icons.Default.Star, false),
        NavItem("Showrooms", Icons.Default.Menu, false),
        NavItem("Explore", Icons.Default.Search, false),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Surface),
    ) {
        // Header — matches SDUI header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Purple)
                .padding(start = 16.dp, end = 16.dp, top = 20.dp, bottom = 12.dp),
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search Tata, Honda, BMW…") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null)
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color.White),
            )
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                tabs.forEachIndexed { index, title ->
                    val selected = selectedTab == index
                    Column(
                        modifier = Modifier
                            .widthIn(min = 40.dp)
                            .clickable { selectedTab = index }
                            .padding(bottom = 2.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = title,
                            color = if (selected) Color.White else Color.White.copy(alpha = 0.72f),
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 15.sp,
                            modifier = Modifier.padding(vertical = 8.dp),
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(3.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(if (selected) Color.White else Color.Transparent),
                        )
                    }
                }
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 12.dp),
            verticalArrangement = Arrangement.spacedBy(22.dp),
        ) {
            // Buy rail
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 18.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    items(buyCards) { card ->
                        OverlayImageCard(card = card, scrim = Navy.copy(alpha = 0.8f))
                    }
                }
            }

            // Sell
            item { SectionTitle("Sell your car") }
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    items(sellCards) { card ->
                        OverlayImageCard(card = card, scrim = Green.copy(alpha = 0.8f))
                    }
                }
            }

            // Loans
            item { SectionTitle("Get loans") }
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(18.dp),
                ) {
                    items(loans) { loan ->
                        Column(
                            modifier = Modifier.width(110.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            AsyncImage(
                                model = loan.imageUrl,
                                contentDescription = loan.title,
                                modifier = Modifier
                                    .size(88.dp)
                                    .clip(CircleShape)
                                    .border(3.dp, Color(0xFF90CAF9), CircleShape),
                                contentScale = ContentScale.Crop,
                            )
                            Text(
                                text = loan.title,
                                fontSize = 12.sp,
                                color = OnSurface,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }

            // Services grid
            item { SectionTitle("Car check services") }
            item {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .height(320.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    userScrollEnabled = false,
                ) {
                    items(services) { service ->
                        Box(
                            modifier = Modifier
                                .height(140.dp)
                                .clip(RoundedCornerShape(16.dp)),
                        ) {
                            AsyncImage(
                                model = service.imageUrl,
                                contentDescription = service.title,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop,
                            )
                            Text(
                                text = service.title,
                                fontSize = 14.sp,
                                color = OnSurface,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xE6FFF6EC))
                                    .padding(10.dp)
                                    .align(Alignment.TopStart),
                            )
                        }
                    }
                }
            }

            // Loved cars header + chips + card
            item {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Used cars you'll love",
                        fontSize = 22.sp,
                        color = OnSurface,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f),
                    )
                    Text(text = "View all", fontSize = 14.sp, color = Purple)
                }
            }
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    item {
                        FilterChip(selected = true, onClick = {}, label = { Text("Recently viewed") })
                    }
                    item {
                        FilterChip(selected = false, onClick = {}, label = { Text("Hot deals") })
                    }
                }
            }
            item {
                Card(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(6.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        AsyncImage(
                            model = "https://images.unsplash.com/photo-1606664515524-ed2f786a0bd6?auto=format&fit=crop&w=1200&q=80",
                            contentDescription = "2022 Audi A4",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .clip(RoundedCornerShape(14.dp)),
                            contentScale = ContentScale.Crop,
                        )
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color(0xFFC62828))
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                        ) {
                            Text("Cars24 Owned", color = Color.White, fontSize = 11.sp)
                        }
                        Text("2022 Audi A4", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = OnSurface)
                        Text("40 TFSI PREMIUM PLUS", fontSize = 13.sp, color = Muted)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("43,059 km", "Petrol", "Auto", "DL10").forEach {
                                FilterChip(selected = false, onClick = {}, label = { Text(it) })
                            }
                        }
                        Text("₹28.20 lakh", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = OnSurface)
                        Text("EMI ₹48,285/m*", fontSize = 13.sp, color = Muted)
                    }
                }
            }

            // Manage vehicle
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Navy)
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Manage your vehicle",
                        fontSize = 18.sp,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f),
                    )
                    Button(onClick = {}) { Text("+ Add vehicle") }
                }
            }
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Navy)
                        .padding(horizontal = 16.dp, vertical = 0.dp)
                        .padding(bottom = 16.dp),
                ) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.height(340.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        userScrollEnabled = false,
                    ) {
                        items(manageItems) { item ->
                            Card(
                                shape = RoundedCornerShape(14.dp),
                                elevation = CardDefaults.cardElevation(2.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                            ) {
                                Column(
                                    modifier = Modifier.padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    AsyncImage(
                                        model = item.imageUrl,
                                        contentDescription = item.title,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(90.dp)
                                            .clip(RoundedCornerShape(10.dp)),
                                        contentScale = ContentScale.Crop,
                                    )
                                    Text(item.title, fontSize = 14.sp, color = OnSurface)
                                }
                            }
                        }
                    }
                }
            }

            // Orbit promo
            item {
                Box(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(18.dp)),
                ) {
                    AsyncImage(
                        model = "https://images.unsplash.com/photo-1549317661-bd32c8ce0db2?auto=format&fit=crop&w=1200&q=80",
                        contentDescription = "Orbit promo",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop,
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xB3000000))
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text("Add your car to Orbit", fontSize = 20.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        Text("Enjoy 3-months Spotify Premium free", fontSize = 13.sp, color = Color(0xFFE5E7EB))
                        Button(onClick = {}) { Text("Add car now") }
                    }
                }
            }

            // Showrooms
            item { SectionTitle("3 showrooms in your city", size = 20) }
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    item {
                        Card(
                            modifier = Modifier.width(300.dp),
                            shape = RoundedCornerShape(18.dp),
                            elevation = CardDefaults.cardElevation(4.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                        ) {
                            Column(modifier = Modifier.padding(bottom = 12.dp)) {
                                AsyncImage(
                                    model = "https://images.unsplash.com/photo-1562519819-016930ada31b?auto=format&fit=crop&w=900&q=80",
                                    contentDescription = "Showroom",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(140.dp)
                                        .clip(RoundedCornerShape(14.dp)),
                                    contentScale = ContentScale.Crop,
                                )
                                Text(
                                    "Gaur City Mall",
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OnSurface,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                )
                                Text(
                                    "Sector 4, Greater Noida",
                                    fontSize = 12.sp,
                                    color = Muted,
                                    modifier = Modifier.padding(horizontal = 12.dp),
                                )
                                Text(
                                    "6.3 km away · Get directions",
                                    fontSize = 12.sp,
                                    color = Purple,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                )
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Button(onClick = {}, modifier = Modifier.weight(1f)) { Text("Call us") }
                                    Button(onClick = {}, modifier = Modifier.weight(1f)) { Text("View") }
                                }
                            }
                        }
                    }
                }
            }

            // Trending
            item {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        "Trending new cars",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnSurface,
                        modifier = Modifier.weight(1f),
                    )
                    Text("View all", fontSize = 14.sp, color = Purple)
                }
            }
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    items(trending) { car ->
                        Card(
                            modifier = Modifier.width(200.dp),
                            shape = RoundedCornerShape(18.dp),
                            elevation = CardDefaults.cardElevation(3.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Text(car.name, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = OnSurface)
                                Text(car.brand, fontSize = 13.sp, color = Muted)
                                AsyncImage(
                                    model = car.imageUrl,
                                    contentDescription = car.name,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(110.dp)
                                        .clip(RoundedCornerShape(12.dp)),
                                    contentScale = ContentScale.Crop,
                                )
                            }
                        }
                    }
                }
            }

            // Promo carousel
            item {
                val pagerState = rememberPagerState(pageCount = { promos.size })
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth()
                        .height(190.dp),
                ) { page ->
                    val promo = promos[page]
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(18.dp)),
                    ) {
                        AsyncImage(
                            model = promo.imageUrl,
                            contentDescription = promo.title,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop,
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(promo.scrim)
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(promo.badge, fontSize = 12.sp, color = Color(0xFFC8E6C9))
                            Text(promo.title, fontSize = 17.sp, color = Color.White, fontWeight = FontWeight.SemiBold)
                            Button(onClick = {}) { Text(promo.cta) }
                        }
                    }
                }
            }

            // Brand strip
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp),
                ) {
                    AsyncImage(
                        model = "https://images.unsplash.com/photo-1503376780353-7e6692767b70?auto=format&fit=crop&w=1400&q=80",
                        contentDescription = "Brand",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop,
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xB34B2EFF)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                "better drives, better lives",
                                color = Color.White,
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold,
                            )
                            Text("Made with love in Gurugram", color = Color.White, fontSize = 13.sp)
                        }
                    }
                }
            }
        }

        // Bottom nav — matches SDUI bottom_nav
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .border(width = 1.dp, color = Color(0xFFE5E7EB))
                .padding(vertical = 10.dp, horizontal = 4.dp),
        ) {
            navItems.forEach { item ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { },
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label,
                        tint = if (item.selected) Purple else Color(0xFF9CA3AF),
                    )
                    Text(
                        text = item.label,
                        fontSize = 11.sp,
                        color = if (item.selected) Purple else Color(0xFF9CA3AF),
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String, size: Int = 22) {
    Text(
        text = text,
        fontSize = size.sp,
        color = OnSurface,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 16.dp),
    )
}

@Composable
private fun OverlayImageCard(card: ImageCard, scrim: Color) {
    Box(
        modifier = Modifier
            .width(168.dp)
            .height(168.dp)
            .clip(RoundedCornerShape(18.dp)),
    ) {
        AsyncImage(
            model = card.imageUrl,
            contentDescription = card.title,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
        )
        Text(
            text = card.title,
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomStart)
                .background(scrim)
                .padding(10.dp),
        )
    }
}
