package kz.bot.timer.ui.mainView.pumps

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kz.bot.timer.ui.settings.SettingsViewModel

@Composable
fun ShowPumps(settingsViewModel: SettingsViewModel) {
    Box(
        modifier = Modifier
            .padding(top = 90.dp, bottom = 40.dp)
            .fillMaxSize()
//            .background(color = Color.Gray)
    ) {

        LazyColumn(
            modifier = Modifier
                .padding(start = 5.dp)
                .fillMaxWidth()

        ) {
            item {
                Text(
                    "       Уставки АВР",
                    modifier = Modifier
                        .padding(bottom = 10.dp),
                    fontSize = 24.sp,
                    color = Color(0xFF009688)
                )
            }

            item {
                Row() {
                    Text(
                        "ПЭН - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //
                    Text(
                        "190",
                        fontSize = 22.sp,
                        color = Color(0xFFFFC107)
                    )
                    Text(
                        "/",
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    Text(
                        "170 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Row() {
                    Text(
                        "MHC ПЭН - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //
                    Text(
                        "1.0",
                        fontSize = 22.sp,
                        color = Color(0xFFFFC107)
                    )
                    Text(
                        "/",
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    Text(
                        "0.9 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Row() {
                    Text(
                        "КЭН-I ст. - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //
                    Text(
                        "4.5",
                        fontSize = 22.sp,
                        color = Color(0xFFFFC107)
                    )
                    Text(
                        "/",
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    Text(
                        "4.0 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Row() {
                    Text(
                        "КЭН-II ст. - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //
                    Text(
                        "17",
                        fontSize = 22.sp,
                        color = Color(0xFFFFC107)
                    )
                    Text(
                        "/",
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    Text(
                        "15 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Row() {
                    Text(
                        "НГО - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //
                    Text(
                        "5",
                        fontSize = 22.sp,
                        color = Color(0xFFFFC107)
                    )
                    Text(
                        "/",
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    Text(
                        "4 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Row() {
                    Text(
                        "МНУ. - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //
                    Text(
                        "6.0",
                        fontSize = 22.sp,
                        color = Color(0xFFFFC107)
                    )
                    Text(
                        "/",
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    Text(
                        "5.5 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Row() {
                    Text(
                        "АМНУ - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //
                    Text(
                        "5.5",
                        fontSize = 22.sp,
                        color = Color(0xFFFFC107)
                    )
                    Text(
                        "/",
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    Text(
                        "4.8 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Row() {
                    Text(
                        "РМНС - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )

                    Text(
                        "0.6 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Row() {
                    Text(
                        "АМНС - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )

                    Text(
                        "0.5 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Row() {
                    Text(
                        "НОС - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //
                    Text(
                        "5",
                        fontSize = 22.sp,
                        color = Color(0xFFFFC107)
                    )
                    Text(
                        "/",
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    Text(
                        "4 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Row() {
                    Text(
                        "НДБ - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //
                    Text(
                        "1.2",
                        fontSize = 22.sp,
                        color = Color(0xFFFFC107)
                    )
                    Text(
                        "/",
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    Text(
                        "0.8 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Row() {
                    Text(
                        "НТВ - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //
                    Text(
                        "3.0",
                        fontSize = 22.sp,
                        color = Color(0xFFFFC107)
                    )
                    Text(
                        "/",
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    Text(
                        "2.5 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }


            item {
                Text(
                    "       Уставки АВР",
                    modifier = Modifier
                        .padding(bottom = 10.dp),
                    fontSize = 24.sp,
                    color = Color(0xFF009688)
                )
            }

            item {
                Row() {
                    Text(
                        "НБЗК - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //
                    Text(
                        "3.0",
                        fontSize = 22.sp,
                        color = Color(0xFFFFC107)
                    )
                    Text(
                        "/",
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    Text(
                        "2.5 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Row() {
                    Text(
                        "МНС ДС - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //
                    Text(
                        "0.8",
                        fontSize = 22.sp,
                        color = Color(0xFFFFC107)
                    )
                    Text(
                        "/",
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    Text(
                        "0.65 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Text(
                    "       Отключение насоса ",
                    modifier = Modifier
                        .padding(bottom = 10.dp),
                    fontSize = 24.sp,
                    color = Color(0xFF009688)
                )
            }
            item {
                Row() {
                    Text(
                        "НДФ - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //


                    Text(
                        "300 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }
            item {
                Row() {
                    Text(
                        "НДТ - ",
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )

                    Text(
                        "300 ",
                        fontSize = 22.sp,
                        color = Color(0xFFDE0C24)
                    )
                    Text(
                        "(кгс/см",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        "2",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 10.sp,
                        color = Color(0xFFCBC7C7)
                    )
                    Text(
                        ")",
                        modifier = Modifier
                            .padding(top = 5.dp),
                        fontSize = 16.sp,
                        color = Color(0xFFCBC7C7)
                    )
                }
            }

            item {
                Text(
                    "       Автоматика",
                    modifier = Modifier
                        .padding(bottom = 10.dp),
                    fontSize = 24.sp,
                    color = Color(0xFF009688)
                )
            }
            item {
                Column() {
                    Text(
                        "Сливной насос",
//                        modifier = Modifier
//                            .padding(bottom = 10.dp),
                        fontSize = 22.sp,
                        color = Color(0xFFA6ACB2)
                    )
                    //
                    Text(
                        "при повышении уровня в ПНД-2 до",
                        fontSize = 18.sp,
                        color = Color.White
                    )
                    Text(
                        " 700мм" ,
                        fontSize = 18.sp,
                        color = Color(0xFFFFC107)
                    )
                    Text(
                        "(при работе сливного насоса) через 4 секунды включается резервный сливной насос. " +
                                "\n\nЕсли уровень продолжает расти, то при достижении",
                        fontSize = 18.sp,
                        color = Color.White
                    )
                    Text(
                        "900мм",
                        fontSize = 18.sp,
                        color = Color(0xFFF44336)
                    )
                    Text(
                        "от прибора, измеряющего уровень в ПНД-2, подается сигнал " +
                                "на открытие клапана РУ-П2К и закрытие задвижки ПО-6 на отборе пара на ПНД-2.",
                        fontSize = 18.sp,
                        color = Color.White
                    )

                    Text(
                        "\nПри понижении уровня до 900мм клапан РУ-П2К закрывается. " +
                                "\nЕсли уровень продолжает снижаться, то при ",
                        fontSize = 18.sp,
                        color = Color.White
                    )

                    Text(
                        "200мм ",
                        fontSize = 18.sp,
                        color = Color.Green
                    )

                    Text(
                        "и полностью закрытом клапане РУ-П2 отключаются сливные насосы и регулятор " +
                                "переключается на клапан РУ-П2К, с помощью которого продолжается регулирование уровня.\n",
                        fontSize = 18.sp,
                        color = Color.White
                    )

                }
            }


        }
    }
}

