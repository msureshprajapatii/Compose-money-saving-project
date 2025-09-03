package com.suresh.hansvahini.bachatmandal.features.memberlist.presentation.ui

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.suresh.hansvahini.bachatmandal.R
import com.suresh.hansvahini.bachatmandal.core.ui.composition.CompositionLocals.LocalNavController
import com.suresh.hansvahini.bachatmandal.features.memberlist.presentation.model.Member
import com.suresh.hansvahini.bachatmandal.features.memberlist.presentation.model.getMemberList

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun Preview() {
    MemberListScreen()
}

@Composable
fun MemberListScreen() {
    val navController = LocalNavController.current
    val context = LocalContext.current
    MemberListContainer(
        members = getMemberList(),
        onMemberClick = {
            Toast.makeText(context, it.name, Toast.LENGTH_SHORT).show()
        },
        onBackClick = {
            Toast.makeText(context, "Back clicked", Toast.LENGTH_SHORT).show()
        },
        onSearchClick = {
            Toast.makeText(context, "Search clicked", Toast.LENGTH_SHORT).show()
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemberListContainer(
    members: List<Member>,
    onMemberClick: (Member) -> Unit,
    onBackClick: () -> Unit,
    onSearchClick: () -> Unit
) {


    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        val personIcon = painterResource(id = R.drawable.ic_person)

        LazyColumn(
            modifier = Modifier
                .padding(top = 10.dp)
                .fillMaxSize()
                .padding(horizontal = 12.dp)
        ) {
            itemsIndexed(members,key = { _, item -> item.id }) { index, member ->
                MemberItem(
                    serial = index + 1,
                    member = member,
                    icon = personIcon,
                    onClick = { onMemberClick(member) }
                )
                //Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun MemberItem(
    serial: Int,
    member: Member,
    icon: Painter,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp, start = 10.dp, end = 10.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(5.dp),
        elevation = CardDefaults.cardElevation(1.dp),
       // colors = CardDefaults.cardColors(containerColor = Color(0xFFFDFDFD)) // Light card color
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Serial number
            Text(
                text = "$serial.",
              //  style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.width(28.dp),
                color = MaterialTheme.colorScheme.onSurface
            )

            // Image placeholder
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(MaterialTheme.shapes.small)
                    .background(Color(0xFFE0E0E0)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = icon,
                    contentDescription = null,
                    tint = Color.DarkGray,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Name
            Text(
                text = member.name,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}