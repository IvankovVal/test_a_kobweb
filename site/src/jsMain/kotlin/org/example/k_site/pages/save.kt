package org.example.k_site.pages

/*
package org.example.k_site.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.StyleVariable
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.forms.Button
import com.varabyte.kobweb.silk.components.forms.TextInput
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.base
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.vh
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Text
import org.example.k_site.components.layouts.PageLayoutData
import org.jetbrains.compose.web.css.AlignItems
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.JustifyContent

// Container that has a tagline and grid on desktop, and just the tagline on mobile
val HeroContainerStyle = CssStyle {
    base { Modifier.fillMaxWidth().gap(2.cssRem) }
    Breakpoint.MD { Modifier.margin { top(20.vh) } }
}

// A demo grid that appears on the homepage because it looks good
val HomeGridStyle = CssStyle.base {
    Modifier
        .gap(0.5.cssRem)
        .width(70.cssRem)
        .height(18.cssRem)
}

private val GridCellColorVar by StyleVariable<Color>()
val HomeGridCellStyle = CssStyle.base {
    Modifier
        .backgroundColor(GridCellColorVar.value())
        .boxShadow(blurRadius = 0.6.cssRem, color = GridCellColorVar.value())
        .borderRadius(1.cssRem)
}

@Composable
private fun GridCell(color: Color, row: Int, column: Int, width: Int? = null, height: Int? = null) {
    Div(
        HomeGridCellStyle.toModifier()
            .setVariable(GridCellColorVar, color)
            .gridItem(row, column, width, height)
            .toAttrs()
    )
}


@InitRoute
fun initHomePage(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData("Home"))
}

@Page
@Layout(".components.layouts.PageLayout")
@Composable
fun HomePage() {
    Box(
        Modifier
            .fillMaxSize()
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .justifyContent(JustifyContent.Center)
            .backgroundColor(org.jetbrains.compose.web.css.Color.whitesmoke)
        ) {
//создать функцию для запрета работы кнопок со знаками
        val expressionState = remember { mutableStateOf("") }
        val btnModifier: Modifier = Modifier
            .padding(4.px)
            .height(50.px)
            .borderRadius(8.px)

            .backgroundColor(if (/*label*/"=" == "!=") Color("#4CAF50") else Color("#eee"))

            .color(if (/*label*/"=" == "!=") org.jetbrains.compose.web.css.Color.white else org.jetbrains.compose.web.css.Color.black)
            .fontWeight(FontWeight.Bold)

        Column(
            modifier = Modifier
                .width(300.px)
                .padding(20.px)
                .backgroundColor(org.jetbrains.compose.web.css.Color.white)
                .borderRadius(15.px),
            horizontalAlignment = Alignment.CenterHorizontally,
        )
        {
            TextInput(
                text = expressionState.value,
                onTextChange = { newText: String -> expressionState.value = newText },
                Modifier
                    .fillMaxWidth()
                    .height(60.px)
                    .margin(bottom = 20.px)
                    .padding( 10.px)
                    .backgroundColor(Color("#f4f4f4"))
                    .borderRadius(8.px)
                    .display(DisplayStyle.Flex)
                    .alignItems(AlignItems.Center)
                    .justifyContent(JustifyContent.FlexEnd)
                    .fontSize(1.5.cssRem),
                readOnly = true, // клавиатура не появится
                )
            Row(

            ) {
                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += "+" }
                ) { Text(value = "+") }

                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += "-" }
                ) { Text(value = "-") }

                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += "*" }
                ) { Text(value = "*") }

                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += ":" }
                ) { Text(value = ":") }
            }
            Row(

            ) {
                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += "0" }
                ) { Text(value = "0") }

                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += "1" }
                ) { Text(value = "1") }

                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += "2" }
                ) { Text(value = "2") }
                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += "3" }
                ) { Text(value = "3") }

            }
            Row() {
                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += "4" }
                ) { Text(value = "4") }
                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += "5" }
                ) { Text(value = "5") }
                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += "6" }
                ) { Text(value = "6") }
                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += "7" }
                ) { Text(value = "7") }
            }
            Row() {
                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += "8" }
                ) { Text(value = "8") }
                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value += "9" }
                ) { Text(value = "9") }
            }
            Row() {
                Button(
                    modifier = btnModifier,
                    onClick = { expressionState.value = getAnswerFromString(expressionState.value) }
                ) { Text(value = "Посчитать") }
            }
        }
    }
}
fun getAnswerFromString(myExpression: String): String {
    val listOfNumbers = myExpression.split("+","-","*",":")
    val num1 = listOfNumbers.get(0).toDouble()
    val num2 = listOfNumbers.get(1).toDouble()
    var operatorPosition: Int = 0
    for (char in myExpression){
        if (char.toString().toIntOrNull() == null)
            operatorPosition = myExpression.indexOf(char)
    }
    when (myExpression[operatorPosition]){
        '+' -> return  (num1 + num2).toString()
        '-' -> return  (num1 - num2).toString()
        '*' ->  return (num1 * num2).toString()
        ':' -> return  (num1 / num2).toString()
        else -> return "ERROR!!!"
    }
}

* */