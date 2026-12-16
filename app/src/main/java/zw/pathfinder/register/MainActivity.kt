package zw.adventurer.pathfinder.register

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class Member(
    var id: Int = 0, var firstName: String = "", var surname: String = "",
    var age: String = "", var sex: String = "", var address: String = "",
    var contact: String = "", var email: String = "", var religion: String = "",
    var hobby: String = "", var club: String = "Pathfinder",
    var className: String = "Friend (10)",
    var captain: String = "", var viceCaptain: String = "", var scribe: String = ""
)
data class Leadership(var director: String = "", var deputy: String = "", var secretary: String = "", var treasurer: String = "", var counselors: String = "")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PathfinderApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PathfinderApp() {
    var members by remember { mutableStateOf(listOf<Member>()) }
    var leadership by remember { mutableStateOf(Leadership()) }
    var tab by remember { mutableIntStateOf(0) }
    var showAdd by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<Member?>(null) }
    var search by remember { mutableStateOf("") }
    var filterClub by remember { mutableStateOf("All") }
    var filterClass by remember { mutableStateOf("All") }

    val pathfinderClasses = listOf("Friend (10)", "Companion (11)", "Explorer (12)", "Ranger (13)", "Voyager (14)", "Guide (15)")
    val adventurerClasses = listOf("Little Lamb (4)", "Eager Beaver (5)", "Busy Bee (6)", "Sunbeam (7)", "Builder (8)", "Helping Hand (9)")
    val allClasses = pathfinderClasses + adventurerClasses

    Scaffold(
        topBar = { TopAppBar(title = { Text("Pathfinder & Adventurer Register") }) },
        floatingActionButton = { if (tab == 0) FloatingActionButton(onClick = { editing = Member(id = (members.maxOfOrNull { it.id } ?: 0) + 1); showAdd = true }) { Text("+") } }
    ) { pad ->
        Column(Modifier.padding(pad).padding(12.dp)) {
            ScrollableTabRow(selectedTabIndex = tab) {
                listOf("Members","Leadership","Classes","Pledge & Law","Flags").forEachIndexed { i, t ->
                    Tab(selected = tab == i, onClick = { tab = i }, text = { Text(t) })
                }
            }

            if (tab == 0) {
                OutlinedTextField(value = search, onValueChange = { search = it }, label = { Text("Search name / surname") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                Row { listOf("All","Pathfinder","Adventurer").forEach { c -> FilterChip(selected = filterClub == c, onClick = { filterClub = c }, label = { Text(c) }, modifier = Modifier.padding(end = 4.dp)) } }
                val filtered = members.filter {
                    (filterClub == "All" || it.club == filterClub) &&
                    (filterClass == "All" || it.className == filterClass) &&
                    (search.isBlank() || (it.firstName + " " + it.surname).contains(search, true))
                }
                Text("Total: ${filtered.size}")
                LazyColumn {
                    items(filtered) { m ->
                        Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                            Column(Modifier.padding(12.dp)) {
                                Text("${m.firstName} ${m.surname} - ${m.club} / ${m.className}", style = MaterialTheme.typography.titleMedium)
                                Text("Age: ${m.age} | Sex: ${m.sex} | Contact: ${m.contact}")
                                Text("Email: ${m.email} | Address: ${m.address}")
                                Text("Religion: ${m.religion} | Hobby: ${m.hobby}")
                                Text("Captain: ${m.captain} | Vice: ${m.viceCaptain} | Scribe: ${m.scribe}")
                                Row {
                                    Button(onClick = { editing = m; showAdd = true }, modifier = Modifier.padding(end = 8.dp)) { Text("Edit") }
                                    Button(onClick = { members = members.filter { it.id != m.id } }, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)) { Text("Remove") }
                                }
                            }
                        }
                    }
                }
            }

            if (tab == 1) {
                Text("Club Leadership", style = MaterialTheme.typography.titleLarge)
                OutlinedTextField(value = leadership.director, onValueChange = { leadership = leadership.copy(director = it) }, label = { Text("Director Name") }, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp))
                OutlinedTextField(value = leadership.deputy, onValueChange = { leadership = leadership.copy(deputy = it) }, label = { Text("Deputy Director") }, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp))
                OutlinedTextField(value = leadership.secretary, onValueChange = { leadership = leadership.copy(secretary = it) }, label = { Text("Secretary") }, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp))
                OutlinedTextField(value = leadership.treasurer, onValueChange = { leadership = leadership.copy(treasurer = it) }, label = { Text("Treasurer") }, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp))
                OutlinedTextField(value = leadership.counselors, onValueChange = { leadership = leadership.copy(counselors = it) }, label = { Text("Counselors / Staff Team") }, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), minLines = 3)
            }

            if (tab == 2) {
                Text("PATHFINDER - Corrected Ages", style = MaterialTheme.typography.titleMedium)
                Text("Friend 10 | Companion 11 | Explorer 12 | Ranger 13 | Voyager 14 | Guide 15")
                Spacer(Modifier.height(12.dp))
                Text("ADVENTURER", style = MaterialTheme.typography.titleMedium)
                Text("Little Lamb 4 | Eager Beaver 5 | Busy Bee 6 | Sunbeam 7 | Builder 8 | Helping Hand 9")
                Spacer(Modifier.height(12.dp))
                Text("Tap a class to filter Members:")
                allClasses.forEach { c -> FilterChip(selected = filterClass == c, onClick = { filterClass = if (filterClass == c) "All" else c; tab = 0 }, label = { Text("$c - ${members.count { it.className == c }}") }) }
            }

            if (tab == 3) {
                LazyColumn {
                    item {
                        Text("PATHFINDER PLEDGE", style = MaterialTheme.typography.titleLarge)
                        Text("By the grace of God, I will be pure, kind, and true. I will keep the Pathfinder Law. I will be a servant of God and a friend to man.")
                        Spacer(Modifier.height(8.dp))
                        Text("PATHFINDER LAW", style = MaterialTheme.typography.titleMedium)
                        Text("1. Keep the morning watch\n2. Do my honest part\n3. Care for my body\n4. Keep a level eye\n5. Be courteous and obedient\n6. Walk softly in the sanctuary\n7. Keep a song in my heart\n8. Go on God's errands")
                        Spacer(Modifier.height(8.dp))
                        Text("PATHFINDER MOTTO: The Love of Christ Compels Me", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(16.dp))
                        Text("ADVENTURER PLEDGE", style = MaterialTheme.typography.titleLarge)
                        Text("Because Jesus loves me, I will always do my best.")
                        Spacer(Modifier.height(8.dp))
                        Text("ADVENTURER LAW", style = MaterialTheme.typography.titleMedium)
                        Text("Jesus can help me to: Be obedient, Be pure, Be true, Be kind, Be respectful, Be attentive, Be helpful, Be cheerful, Be thoughtful, Be reverent.")
                        Spacer(Modifier.height(8.dp))
                        Text("ADVENTURER MOTTO: Because Jesus Loves Me, I Can Do My Best", style = MaterialTheme.typography.titleMedium)
                    }
                }
            }

            if (tab == 4) {
                Text("ADVENTIST YOUTH FLAGS", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(8.dp))
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Box(Modifier.fillMaxWidth().height(40.dp).background(Color.Red))
                        Box(Modifier.fillMaxWidth().height(40.dp).background(Color.White))
                        Text("PATHFINDER FLAG - Red & White - Red = Blood of Christ, White = Purity")
                    }
                }
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Box(Modifier.fillMaxWidth().height(40.dp).background(Color(0xFF1565C0)))
                        Box(Modifier.fillMaxWidth().height(40.dp).background(Color.White))
                        Text("ADVENTURER FLAG - Blue & White - Blue = Loyalty, White = Purity")
                    }
                }
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Box(Modifier.fillMaxWidth().height(40.dp).background(Color(0xFFB71C1C)))
                        Box(Modifier.fillMaxWidth().height(40.dp).background(Color.White))
                        Text("ADVENTIST YOUTH FLAG - Red & White with AY Emblem")
                    }
                }
            }
        }

        if (showAdd && editing != null) {
            var m by remember(editing!!.id) { mutableStateOf(editing!!) }
            AlertDialog(
                onDismissRequest = { showAdd = false },
                title = { Text("Add / Edit Member") },
                text = {
                    LazyColumn { item {
                        Column {
                            OutlinedTextField(value = m.firstName, onValueChange = { m = m.copy(firstName = it) }, label = { Text("First Name") })
                            OutlinedTextField(value = m.surname, onValueChange = { m = m.copy(surname = it) }, label = { Text("Surname") })
                            OutlinedTextField(value = m.age, onValueChange = { m = m.copy(age = it) }, label = { Text("Age") })
                            OutlinedTextField(value = m.sex, onValueChange = { m = m.copy(sex = it) }, label = { Text("Sex") })
                            OutlinedTextField(value = m.address, onValueChange = { m = m.copy(address = it) }, label = { Text("Address") })
                            OutlinedTextField(value = m.contact, onValueChange = { m = m.copy(contact = it) }, label = { Text("Contact Number") })
                            OutlinedTextField(value = m.email, onValueChange = { m = m.copy(email = it) }, label = { Text("Email") })
                            OutlinedTextField(value = m.religion, onValueChange = { m = m.copy(religion = it) }, label = { Text("Religion") })
                            OutlinedTextField(value = m.hobby, onValueChange = { m = m.copy(hobby = it) }, label = { Text("Hobby") })
                            OutlinedTextField(value = m.captain, onValueChange = { m = m.copy(captain = it) }, label = { Text("Captain Name") })
                            OutlinedTextField(value = m.viceCaptain, onValueChange = { m = m.copy(viceCaptain = it) }, label = { Text("Vice Captain") })
                            OutlinedTextField(value = m.scribe, onValueChange = { m = m.copy(scribe = it) }, label = { Text("Scribe") })
                            Row {
                                Button(onClick = { m = m.copy(club = "Pathfinder", className = "Friend (10)") }) { Text("Pathfinder") }
                                Spacer(Modifier.width(8.dp))
                                Button(onClick = { m = m.copy(club = "Adventurer", className = "Little Lamb (4)") }) { Text("Adventurer") }
                            }
                            Text("Club: ${m.club} - Class: ${m.className}")
                            (if (m.club == "Pathfinder") pathfinderClasses else adventurerClasses).forEach { cl -> FilterChip(selected = m.className == cl, onClick = { m = m.copy(className = cl) }, label = { Text(cl) }) }
                        }
                    } }
                },
                confirmButton = { Button(onClick = { members = if (members.any { it.id == m.id }) members.map { if (it.id == m.id) m else it } else members + m; showAdd = false }) { Text("Save") } },
                dismissButton = { TextButton(onClick = { showAdd = false }) { Text("Cancel") } }
            )
        }
    }
}