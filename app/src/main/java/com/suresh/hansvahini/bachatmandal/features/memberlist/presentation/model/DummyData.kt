package com.suresh.hansvahini.bachatmandal.features.memberlist.presentation.model

import android.content.Context
import androidx.compose.runtime.Composable
import com.suresh.hansvahini.bachatmandal.R
import com.suresh.hansvahini.bachatmandal.core.local.language.localizedStringResource

data class Member(
    val id: String,
    val name: String
)

@Composable
fun getMemberList(): List<Member> {
    return listOf(
        Member("virambhai001", localizedStringResource(R.string.virambhai001)),
        Member("mahesh002", localizedStringResource(R.string.mahesh002)),
        Member("jiyansh003", localizedStringResource(R.string.jiyansh003)),
        Member("vijay004", localizedStringResource(R.string.vijay004)),
        Member("aarati005", localizedStringResource(R.string.aarati005)),
        Member("shivanshi006", localizedStringResource(R.string.shivanshi006)),
        Member("vipul007", localizedStringResource(R.string.vipul007)),
        Member("priyanka008", localizedStringResource(R.string.priyanka008)),
        Member("aarav009", localizedStringResource(R.string.aarav009)),
        Member("vishnubhai010", localizedStringResource(R.string.vishnubhai010)),
        Member("rekha011", localizedStringResource(R.string.rekha011)),
        Member("nilesh012", localizedStringResource(R.string.nilesh012)),
        Member("kadvabhai013", localizedStringResource(R.string.kadvabhai013)),
        Member("jalpesh014", localizedStringResource(R.string.jalpesh014)),
        Member("riddhi015", localizedStringResource(R.string.riddhi015)),
        Member("mitesh016", localizedStringResource(R.string.mitesh016)),
        Member("prabhat017", localizedStringResource(R.string.prabhat017)),
        Member("jigar018", localizedStringResource(R.string.jigar018)),
        Member("anita019", localizedStringResource(R.string.anita019)),
        Member("jamnaben020", localizedStringResource(R.string.jamnaben020)),
        Member("baldev021", localizedStringResource(R.string.baldev021)),
        Member("manju022", localizedStringResource(R.string.manju022)),
        Member("piyush023", localizedStringResource(R.string.piyush023)),
        Member("nikita024", localizedStringResource(R.string.nikita024)),
        Member("vanabhai025", localizedStringResource(R.string.vanabhai025)),
        Member("sharda026", localizedStringResource(R.string.sharda026)),
        Member("raju027", localizedStringResource(R.string.raju027)),
        Member("bharat028", localizedStringResource(R.string.bharat028)),
        Member("kuldeep029", localizedStringResource(R.string.kuldeep029)),
        Member("siddhi030", localizedStringResource(R.string.siddhi030)),
        Member("manshi031", localizedStringResource(R.string.manshi031)),
        Member("valjibhai032", localizedStringResource(R.string.valjibhai032)),
        Member("vijay033", localizedStringResource(R.string.vijay033)),
        Member("prinsa034", localizedStringResource(R.string.prinsa034)),
        Member("gandabhai035", localizedStringResource(R.string.gandabhai035)),
        Member("gauriben036", localizedStringResource(R.string.gauriben036)),
        Member("jitendra037", localizedStringResource(R.string.jitendra037)),
        Member("suresh038", localizedStringResource(R.string.suresh038)),
        Member("ranjeet039", localizedStringResource(R.string.ranjeet039)),
        Member("krupa040", localizedStringResource(R.string.krupa040)),
        Member("darshil041", localizedStringResource(R.string.darshil041)),
        Member("jamnaben042", localizedStringResource(R.string.jamnaben042)),
        Member("haresh043", localizedStringResource(R.string.haresh043)),
        Member("riyansh044", localizedStringResource(R.string.riyansh044)),
        Member("baldev045", localizedStringResource(R.string.baldev045)),
        Member("pravin046", localizedStringResource(R.string.pravin046)),
        Member("daksh047", localizedStringResource(R.string.daksh047)),
        Member("mahi048", localizedStringResource(R.string.mahi048)),
        Member("bharat049", localizedStringResource(R.string.bharat049)),
        Member("aashish050", localizedStringResource(R.string.aashish050)),
        Member("jinal051", localizedStringResource(R.string.jinal051)),
        Member("babu052", localizedStringResource(R.string.babu052)),
        Member("mehul053", localizedStringResource(R.string.mehul053)),
        Member("aaryan054", localizedStringResource(R.string.aaryan054)),
        Member("keshabhai055", localizedStringResource(R.string.keshabhai055)),
        Member("nilesh056", localizedStringResource(R.string.nilesh056)),
        Member("jayesh057", localizedStringResource(R.string.jayesh057)),
        Member("somabhai058", localizedStringResource(R.string.somabhai058)),
        Member("anvika059", localizedStringResource(R.string.anvika059)),
        Member("vijay060", localizedStringResource(R.string.vijay060)),
        Member("jagruti061", localizedStringResource(R.string.jagruti061)),
        Member("raju062", localizedStringResource(R.string.raju062)),
        Member("gomtiben063", localizedStringResource(R.string.gomtiben063)),
    )
}