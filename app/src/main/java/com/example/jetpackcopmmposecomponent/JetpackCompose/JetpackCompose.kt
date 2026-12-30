package com.example.jetpackcopmmposecomponent.JetpackCompose

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.tooling.preview.Preview
import com.example.jetpackcopmmposecomponent.component.`43_snackbar`.AppSnackbar
import com.example.jetpackcopmmposecomponent.component.ExposedDropdownMenu.ExposedDropdownMenuComposable
import com.example.jetpackcopmmposecomponent.component.ImageCarousel.ImageCarousel
import com.example.jetpackcopmmposecomponent.component.MLKitDocumentScanner.MLKitDocumentScanner
import com.example.jetpackcopmmposecomponent.component.MarqueeText.MarqueeTextLayout
import com.example.jetpackcopmmposecomponent.component.OtpTextfield.OtpTextField
import com.example.jetpackcopmmposecomponent.component.TranslucentStatusBar.TranslucentStatusBar
import com.example.jetpackcopmmposecomponent.component.dateandtimepicker.DatePickerComposable
import com.example.jetpackcopmmposecomponent.component.dateandtimepicker.DateRangePickerComposable
import com.example.jetpackcopmmposecomponent.component.dateandtimepicker.TimePickerComposable
import com.example.jetpackcopmmposecomponent.component.dateandtimepicker.TimePickerComposables
import com.example.jetpackcopmmposecomponent.component.password_validation_realtime.PasswordValidationScreen
import com.example.jetpackcopmmposecomponent.ui.theme.JetpackComposeComponentTheme

class JetpackCompose : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                android.graphics.Color.TRANSPARENT,
                Color.Transparent.toArgb()
            ),
            navigationBarStyle = SystemBarStyle.auto(
                android.graphics.Color.TRANSPARENT,
                Color.Transparent.toArgb()
            )
        )

        setContent {

            val scope = rememberCoroutineScope()

            JetpackComposeComponentTheme {
                TranslucentStatusBar(color = Color.Transparent)
                Scaffold (
                    snackbarHost = {
                        SnackbarHost(
                            hostState = AppSnackbar.snackbarHostState
                        )
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .statusBarsPadding()
                ) {

                    ComposePreview()
                }
            }

        }
    }

    @Preview(
        showBackground = true,
        showSystemUi = true,
        name = "Light Mode",
        uiMode = Configuration.UI_MODE_NIGHT_NO
    )
    @Preview(
        showBackground = true,
        showSystemUi = true,
        name = "Night Mode",
        uiMode = Configuration.UI_MODE_NIGHT_YES
    )
    @Composable
    fun ComposePreview(modifier: Modifier = Modifier) {
        JetpackComposeComponentTheme {
            val scaffoldState = rememberScaffoldState()

            //TextLayout(name = "Android", modifier = modifier)
            //ButtonComposableLayout()
            //ButtonLayout()
            //ButtonComposable()
            //ButtonExample()
            //ColumnComposable()
            //RowComposable()
            //BoxComposable()
            //BoxLayout()
            //SurfaceComposable()
            //CardComposable()
            //CardExample()
            //CounterApp(modifier = modifier)
            //ImageComposable()
            //IconsComposable()
            //ImageAndIcon()
            //TextFieldComposable()
            //TextFieldLayout()
            //TextFieldsLayout()
            //ChipsComposable()
            //FilterChipLayout()
            //LazyColumnComposable()
            //LazyRowComposable()
            //LazyVerticalGridComposable()
            //LazyHorizontalGridComposable()
            //LazyVerticalStaggeredGridComposable()
            //LazyHorizontalStaggeredGridComposable()
            //CheckBoxScreen()
            //CheckBoxComposable()
            //CheckBoxUi()
            //CheckboxMinimalExample()
            //CheckboxParentExamples()
            //TopAppBarComp()
            //TopAppBarCompo()
            //ScaffoldComponent()
            //ScaffoldComposable()
            //StarBucksNavigation()
            //ComposableBottomSheet()
            //NavigationDrawerComposable()
            //alertDialog()
            //DialogScreen()
            //AlertDialogScreen()
            //DialogComposable()
            //BottomSheetComposable()
            //SideEffectComposable()
            //DisposableEffectComposable(modifier = modifier)
            //SideEffectsComposable(modifier=modifier)
            //RememberCoroutineScopeComposable(modifier = modifier)
            //RememberUpdateStateComposable(modifier = modifier)
            //ProduceStateComposable(modifier = modifier)
            //DerivedStateComposable(modifier = modifier)
            //LazyListScreen()
            //ExposedDropdownMenuComposable()
            //LazyVerticalStgGridComposable(modifier = modifier)
            //LazyHorizontalStgGridComposable(modifier = modifier)
            //TimePickerComposable()
            //DateRangePickerComposable()
            //DatePickerComposable()
            //PickImageFromGallery()
            //PickImageFromCamera()
            //ShowSwitch(modifier = modifier)
            //RadioButtonLayout()
            //HorizontalPagerScreen()
            //VerticalPagerScreen()
            //TabViewLayout(modifier = modifier)
            //CustomTitleBar()
            //CustomToggleButton()
            PasswordValidationScreen()
            //MultiplePhotoPickerFromGallery()
            //DrawingScreen()
            //SegmentedButtonsComposable()
            //OtpTextField()
            //LottieAnimationComposable()
            //ImageLoaderComposable()
            //ImageForCoilComposable()
            //MLKitDocumentScanner()
            //RemoveItemsBySwiping()
            //BlurImages()
            //SharedElementTransition()
            //OverflowIndicator()
            //AdaptiveListDetailLayout()
            //ImageCarousel()
            //MarqueeTextLayout()
            //NetworkScreen()
            //PullToRefresh()
            // VideoScreen()
            //ShowCustomDeleteDialog()
            //CustomProgressScreen()
            //LoadingDialogSscreen()
            //BadgeExample()
            //BadgeInteractiveExample()
            //ModalBottomSheetExample()
            //PartialBottomSheet()
            //FloatingActionButtonExample()
            //IconButtonsExample()
            //Carousel()
            //Chip()
            //DatePickerDocked()
            //ShowDatePickerModal()
            //DialogExamples()
            //Divider()
            //MinimalDropdownMenu()
            //LongBasicDropdownMenu()
            //DropdownMenuWithDetails()
//            DetailedDrawerExample(
//                content = {}
//            )
            //NavigationRailExample()
            //LinearDeterminateIndicator()
            //IndeterminateCircularIndicator()
            //PullToRefreshBasic()
            //PullToRefreshCustomStyle()
            //RadioButtonSingleSelection()
            //Resources()
            //Searchbar()
            //Slider()
            //SnackBarScreen()
            //SwitchExample()
            //TimePickerComposables()
            //ClusterMapScreen()
        }

    }
}

