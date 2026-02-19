package org.example.k_site.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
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
import org.jetbrains.compose.web.dom.H2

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
    var display by remember { mutableStateOf("") }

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
    // Центрирование калькулятора на странице

    Box(
        Modifier
            .fillMaxSize()
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .justifyContent(JustifyContent.Center)
            .backgroundColor(org.jetbrains.compose.web.css.Color.whitesmoke)
        //.toAttrs()
    ) {
        Div(
            Modifier
                .width(300.px)
                .padding(20.px)
                .backgroundColor(org.jetbrains.compose.web.css.Color.white)
                .borderRadius(15.px)
                //.boxShadow(0.px, 4.px, 20.px, rgba(0, 0, 0, 0.1))
                .toAttrs()
        ) {
            H2 { Text("Kobweb Calculator") }

            // Экран калькулятора
            TextInput(
                text = display,
                onTextChange =  { newText: String -> display = newText },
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
                readOnly = true,
            )
            // Сетка кнопок
            SimpleGrid(
                numColumns(4),
                Modifier
                    .gap(10.px)
                //.toAttrs()
            ) {
                val buttons = listOf(
                    "7", "8", "9", ":",
                    "4", "5", "6", "*",
                    "1", "2", "3", "-",
                    "C", "0", "=", "+"
                )


                buttons.forEach { label ->
                    Button(
                        onClick = {
                            when {
                                label == "C" -> {
                                    display = ""
                                }
                                label == "=" -> display += " = ${getAnswerFromString(display)}"//  calculate()
                                label in listOf(
                                    "7", "8", "9", ":",
                                    "4", "5", "6", "*",
                                    "1", "2", "3", "-",
                                    "C", "0", "+"
                                ) -> display += label
                                else -> display = "Ошибка"
                            }
                        },
                        Modifier
                            .height(50.px)
                            .borderRadius(8.px)
                            .backgroundColor(if (label == "=") Color("#4CAF50") else Color("#eee"))
                            .color(if (label == "=") org.jetbrains.compose.web.css.Color.white else org.jetbrains.compose.web.css.Color.black)
                            .fontWeight(FontWeight.Bold)
                        //.toAttrs()
                    ) {
                        Text(label)
                    }
                }
            }
        }
    }
}
