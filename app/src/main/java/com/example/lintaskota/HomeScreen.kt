package com.example.lintaskota

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val Poppins = FontFamily(
    Font(R.font.poppins_regular, FontWeight.Normal),
    Font(R.font.poppins_medium, FontWeight.Medium),
    Font(R.font.poppins_semibold, FontWeight.SemiBold),
    Font(R.font.poppins_bold, FontWeight.Bold)
)

val PrimaryBlue = Color(0xFF1A73E8)
val AccentOrange = Color(0xFFFF9800)
val BackgroundGray = Color(0xFFF8F9FA)
val TextGray = Color(0xFF757575)

@Composable
fun LintasKotaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = PrimaryBlue,
            secondary = AccentOrange,
            background = Color.White,
            surface = Color.White
        ),
        typography = Typography(
            titleLarge = TextStyle(
                fontFamily = Poppins,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            ),
            titleMedium = TextStyle(
                fontFamily = Poppins,
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp
            ),
            bodyLarge = TextStyle(
                fontFamily = Poppins,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp
            ),
            bodyMedium = TextStyle(
                fontFamily = Poppins,
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp
            ),
            labelLarge = TextStyle(
                fontFamily = Poppins,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp
            )
        ),
        content = content
    )
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    // Determine if the screen is expanded (breakpoint >= 600dp)
    val configuration = LocalConfiguration.current
    val isExpanded = configuration.screenWidthDp >= 600

    Row(modifier = modifier.fillMaxSize()) {
        // Show Navigation Rail for expanded screens
        if (isExpanded) {
            LintasKotaNavigationRail()
        }
        Scaffold(
            bottomBar = {
                // Show Bottom Navigation only for non-expanded screens
                if (!isExpanded) {
                    LintasKotaBottomNavigation()
                }
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(BackgroundGray)
                    .verticalScroll(rememberScrollState())
            ) {
                HeaderSection()
                PromoBanner()
                SearchTripForm()
                BestOffersSection()
                AdvantagesSection()
                ServiceStatsSection()
                PopularRoutesSection()
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun HeaderSection(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.titleLarge,
                color = PrimaryBlue
            )
            Text(
                text = stringResource(R.string.developer_info),
                style = MaterialTheme.typography.bodySmall,
                color = TextGray,
                fontSize = 10.sp
            )
        }
        Icon(
            painter = painterResource(R.drawable.local_taxi_24px),
            contentDescription = null,
            tint = PrimaryBlue,
            modifier = Modifier.size(32.dp)
        )
    }
}

@Composable
fun PromoBanner(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(180.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Box {
            Image(
                painter = painterResource(R.drawable.hiace_promo),
                contentDescription = stringResource(R.string.hiace_promo_desc),
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f))
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.promo_text),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = AccentOrange),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(36.dp)
                ) {
                    Text(
                        text = stringResource(R.string.booking_now),
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun SearchTripForm(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.search_trip_title),
                style = MaterialTheme.typography.titleMedium,
                color = Color.Black
            )
            
            SearchField(
                label = stringResource(R.string.kota_asal),
                value = "Makassar",
                iconRes = R.drawable.search_px
            )
            
            SearchField(
                label = stringResource(R.string.kota_tujuan),
                value = "Palopo",
                iconRes = R.drawable.search_px
            )
            
            SearchField(
                label = stringResource(R.string.tanggal_perjalanan),
                value = "20 Okt 2024",
                iconRes = R.drawable.ic_symbols_history
            )
            
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
            ) {
                Text(
                    text = stringResource(R.string.cari_perjalanan),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun SearchField(label: String, value: String, iconRes: Int, modifier: Modifier = Modifier) {
    Column(modifier = modifier.clickable { }) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = TextGray
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = null,
                tint = PrimaryBlue,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp
            )
        }
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp), color = Color(0xFFEEEEEE))
    }
}

@Composable
fun BestOffersSection(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(vertical = 8.dp)) {
        Text(
            text = stringResource(R.string.penawaran_terbaik),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(3) {
                OfferCard()
            }
        }
    }
}

@Composable
fun OfferCard(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.width(260.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column {
            Box {
                Image(
                    painter = painterResource(R.drawable.hiace_promo),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp),
                    contentScale = ContentScale.Crop
                )
                Surface(
                    modifier = Modifier
                        .padding(10.dp)
                        .align(Alignment.TopStart),
                    color = AccentOrange,
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = stringResource(R.string.diskon_label),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Makassar - Palopo",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Text(
                    text = "Toyota Hiace Executive",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextGray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = "Rp 180.000",
                        style = MaterialTheme.typography.bodyLarge,
                        color = PrimaryBlue,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = " " + stringResource(R.string.per_orang),
                        style = MaterialTheme.typography.bodySmall,
                        color = TextGray,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun AdvantagesSection(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = stringResource(R.string.keuntungan_title),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            AdvantageItem(
                iconRes = R.drawable.local_taxi_24px,
                title = stringResource(R.string.sopir_terverifikasi)
            )
            AdvantageItem(
                iconRes = R.drawable.ic_home,
                title = stringResource(R.string.armada_bersih)
            )
            AdvantageItem(
                iconRes = R.drawable.search_px,
                title = stringResource(R.string.lokasi_realtime)
            )
        }
    }
}

@Composable
fun AdvantageItem(iconRes: Int, title: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.width(100.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            modifier = Modifier.size(56.dp),
            color = PrimaryBlue.copy(alpha = 0.1f),
            shape = RoundedCornerShape(16.dp)
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = null,
                tint = PrimaryBlue,
                modifier = Modifier
                    .padding(14.dp)
                    .size(28.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            lineHeight = 16.sp
        )
    }
}

@Composable
fun ServiceStatsSection(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            StatItem(label = stringResource(R.string.ulasan_count), iconRes = R.drawable.star_px)
            HorizontalDivider(color = Color(0xFFF5F5F5))
            StatItem(label = stringResource(R.string.mitra_count), iconRes = R.drawable.local_taxi_24px)
            HorizontalDivider(color = Color(0xFFF5F5F5))
            StatItem(label = stringResource(R.string.rute_count), iconRes = R.drawable.search_px)
        }
    }
}

@Composable
fun StatItem(label: String, iconRes: Int, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            tint = AccentOrange,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp
        )
    }
}

@Composable
fun PopularRoutesSection(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(vertical = 8.dp)) {
        Text(
            text = stringResource(R.string.rute_populer),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(5) {
                PopularRouteCard()
            }
        }
    }
}

@Composable
fun PopularRouteCard(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.width(180.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color(0xFFEEEEEE)),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Makassar → Palopo",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Mulai Rp 180k",
                style = MaterialTheme.typography.bodySmall,
                color = PrimaryBlue,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun LintasKotaBottomNavigation(modifier: Modifier = Modifier) {
    NavigationBar(
        modifier = modifier,
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            icon = { Icon(painterResource(R.drawable.ic_home), contentDescription = null) },
            label = { Text(stringResource(R.string.home)) },
            selected = true,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PrimaryBlue,
                selectedTextColor = PrimaryBlue,
                unselectedIconColor = TextGray,
                unselectedTextColor = TextGray,
                indicatorColor = PrimaryBlue.copy(alpha = 0.1f)
            )
        )
        NavigationBarItem(
            icon = { Icon(painterResource(R.drawable.ic_pesan), contentDescription = null) },
            label = { Text(stringResource(R.string.pesan)) },
            selected = false,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = TextGray,
                unselectedTextColor = TextGray
            )
        )
        NavigationBarItem(
            icon = { Icon(painterResource(R.drawable.ic_symbols_history), contentDescription = null) },
            label = { Text(stringResource(R.string.riwayat)) },
            selected = false,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = TextGray,
                unselectedTextColor = TextGray
            )
        )
    }
}

@Composable
fun LintasKotaNavigationRail(modifier: Modifier = Modifier) {
    NavigationRail(
        modifier = modifier,
        containerColor = Color.White,
        header = {
            Icon(
                painter = painterResource(R.drawable.local_taxi_24px),
                contentDescription = null,
                tint = PrimaryBlue,
                modifier = Modifier.padding(vertical = 12.dp).size(32.dp)
            )
        }
    ) {
        NavigationRailItem(
            icon = { Icon(painterResource(R.drawable.ic_home), contentDescription = null) },
            label = { Text(stringResource(R.string.home)) },
            selected = true,
            onClick = { },
            colors = NavigationRailItemDefaults.colors(
                selectedIconColor = PrimaryBlue,
                selectedTextColor = PrimaryBlue,
                unselectedIconColor = TextGray,
                unselectedTextColor = TextGray,
                indicatorColor = PrimaryBlue.copy(alpha = 0.1f)
            )
        )
        NavigationRailItem(
            icon = { Icon(painterResource(R.drawable.ic_pesan), contentDescription = null) },
            label = { Text(stringResource(R.string.pesan)) },
            selected = false,
            onClick = { },
            colors = NavigationRailItemDefaults.colors(
                unselectedIconColor = TextGray,
                unselectedTextColor = TextGray
            )
        )
        NavigationRailItem(
            icon = { Icon(painterResource(R.drawable.ic_symbols_history), contentDescription = null) },
            label = { Text(stringResource(R.string.riwayat)) },
            selected = false,
            onClick = { },
            colors = NavigationRailItemDefaults.colors(
                unselectedIconColor = TextGray,
                unselectedTextColor = TextGray
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    LintasKotaTheme {
        HomeScreen()
    }
}

@Preview(showBackground = true, widthDp = 800)
@Composable
fun HomeScreenExpandedPreview() {
    LintasKotaTheme {
        HomeScreen()
    }
}
