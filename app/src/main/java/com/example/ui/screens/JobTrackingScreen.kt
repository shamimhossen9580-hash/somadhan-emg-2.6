package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarHalf
import androidx.compose.material.icons.filled.StarOutline
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.entity.BidEntity
import com.example.data.entity.PlatformSettingEntity
import com.example.data.entity.ProblemEntity
import com.example.data.entity.UserEntity
import com.example.data.repository.SomadhanRepository
import com.example.ui.viewmodel.SomadhanViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import com.example.ui.components.CategoryIconHelper
import com.example.ui.components.ExtraAmountPaymentConfirmationDialog
import com.example.ui.components.MerchantPaymentDialog
import com.example.ui.components.PaymentConfirmationDialog
import com.example.ui.navigation.Screen
import com.example.util.DistanceUtil
import com.example.util.LocationHelper
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.delay
import com.example.ui.theme.SomadhanBg
import com.example.ui.theme.SomadhanBorder
import com.example.ui.theme.SomadhanCardBg
import com.example.ui.theme.SomadhanDivider
import com.example.ui.theme.SomadhanError
import com.example.ui.theme.SomadhanErrorLight
import com.example.ui.theme.SomadhanInfo
import com.example.ui.theme.SomadhanInfoLight
import com.example.ui.theme.SomadhanOrange
import com.example.ui.theme.SomadhanOrangeContainer
import com.example.ui.theme.SomadhanOrangeLight
import com.example.ui.theme.SomadhanOrangePressed
import com.example.ui.theme.SomadhanSuccess
import com.example.ui.theme.SomadhanSuccessLight
import com.example.ui.theme.SomadhanSurfaceVariant
import com.example.ui.theme.SomadhanTextHint
import com.example.ui.theme.SomadhanTextPrimary
import com.example.ui.theme.SomadhanTextSecondary
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.launch

/**
 * JobTrackingScreen: Live map tracking interface for both User and Solver.
 * Implements the exact UX/UI specified in mockup:
 * - Top Bar: Back button + ETA pill card
 * - Map: Markers for User and Solver, connected by route line, auto-fit camera
 * - Bottom Sheet: Status badge, 4-step progress stepper, other party profile + Call/Chat,
 *   job summary card, and role-driven CTA action button.
 */
@Composable
fun JobTrackingScreen(
    problemId: String,
    viewModel: SomadhanViewModel,
    onNavigateBack: () -> Unit,
    onNavigate: (String) -> Unit
) {
    val context = LocalContext.current
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()
    val allProblems by viewModel.allProblems.collectAsStateWithLifecycle()
    val allUsers by viewModel.allUsers.collectAsStateWithLifecycle()
    val allPlatformSettings by viewModel.allPlatformSettings.collectAsStateWithLifecycle()
    val allBids by viewModel.allBids.collectAsStateWithLifecycle()

    // Find problem from stream or observe by ID
    val problem = allProblems.find { it.id == problemId }

    if (problem == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SomadhanBg),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CircularProgressIndicator(color = SomadhanOrange)
                Text(
                    text = "কাজের তথ্য লোড হচ্ছে...",
                    fontSize = 14.sp,
                    color = SomadhanTextSecondary
                )
            }
        }
        return
    }

    val isUserRole = currentUser?.id == problem.userId || currentUser?.role != "SOLVER"
    val role = if (isUserRole) "USER" else "SOLVER"

    // Identify other party
    val otherUser = remember(problem, allUsers, isUserRole) {
        if (isUserRole) {
            val solverId = problem.acceptedSolverId
            allUsers.find { it.id == solverId }
        } else {
            allUsers.find { it.id == problem.userId }
        }
    }

    // Default Coordinates from ProblemEntity
    val userLat = remember(problem) { if (problem.latitude != 0.0) problem.latitude else 23.7557 }
    val userLng = remember(problem) { if (problem.longitude != 0.0) problem.longitude else 90.3644 }

    // Solver Live Location (falls back to solver's profile location or offset coordinate)
    var solverLat by remember(problem, otherUser) {
        val sLat = problem.solverLiveLat ?: if (isUserRole) {
            otherUser?.latitude?.takeIf { it != 0.0 } ?: (userLat + 0.0095)
        } else {
            currentUser?.latitude?.takeIf { it != 0.0 } ?: (userLat + 0.0095)
        }
        mutableDoubleStateOf(sLat)
    }
    var solverLng by remember(problem, otherUser) {
        val sLng = problem.solverLiveLng ?: if (isUserRole) {
            otherUser?.longitude?.takeIf { it != 0.0 } ?: (userLng + 0.0075)
        } else {
            currentUser?.longitude?.takeIf { it != 0.0 } ?: (userLng + 0.0075)
        }
        mutableDoubleStateOf(sLng)
    }

    // Distance calculation
    val distanceKm = remember(userLat, userLng, solverLat, solverLng) {
        DistanceUtil.calculateDistanceKm(solverLat, solverLng, userLat, userLng)
    }

    // Estimated travel time (Assuming ~15 km/h in city traffic, or roughly 4 mins per km)
    val etaMinutes = remember(distanceKm) {
        val mins = (distanceKm * 4.5).toInt().coerceAtLeast(2)
        mins
    }

    val status = problem.jobStatus ?: if (problem.status == "COMPLETED") "JOB_COMPLETED" else "ACCEPTED"
    val isJobActive = status != "BROADCASTING" && status != "JOB_COMPLETED" && status != "CANCELLED" && problem.status != "COMPLETED" && problem.status != "CANCELLED"

    // 6.1 Solver Real-time GPS Location Broadcasting:
    // If role == "SOLVER" and job is active, collect LocationHelper.observeRealtimeLocation(context)
    // and periodically push lightweight partial coordinates to Room & Firestore.
    // 6.4 Cleanup: When job becomes completed/cancelled or screen disposes, LaunchedEffect automatically cancels the Flow.
    LaunchedEffect(problemId, isJobActive, isUserRole) {
        if (!isUserRole && isJobActive) {
            LocationHelper.observeRealtimeLocation(context).collect { locationResult ->
                solverLat = locationResult.latitude
                solverLng = locationResult.longitude
                viewModel.updateSolverLiveLocation(
                    problemId = problemId,
                    lat = locationResult.latitude,
                    lng = locationResult.longitude
                )
            }
        }
    }

    // 6.3 User Real-time Firestore Document Snapshot Listener:
    // If role == "USER" and job is active, attach addSnapshotListener on the problem doc to reflect solver moves immediately.
    // 6.4 Cleanup: ListenerRegistration is automatically removed in onDispose or when job status changes.
    DisposableEffect(problemId, isJobActive, isUserRole) {
        if (isUserRole && isJobActive) {
            val registration = try {
                FirebaseFirestore.getInstance().collection("problems").document(problemId)
                    .addSnapshotListener { snapshot, error ->
                        if (error != null || snapshot == null || !snapshot.exists()) return@addSnapshotListener
                        val sLat = (snapshot.get("solverLiveLat") as? Number)?.toDouble()
                            ?: snapshot.getString("solverLiveLat")?.toDoubleOrNull()
                        val sLng = (snapshot.get("solverLiveLng") as? Number)?.toDouble()
                            ?: snapshot.getString("solverLiveLng")?.toDoubleOrNull()
                        if (sLat != null && sLng != null && sLat != 0.0 && sLng != 0.0) {
                            solverLat = sLat
                            solverLng = sLng
                        }
                    }
            } catch (_: Exception) {
                null
            }

            onDispose {
                try {
                    registration?.remove()
                } catch (_: Exception) {}
            }
        } else {
            onDispose {}
        }
    }

    // Update solverLat / solverLng whenever ProblemEntity from Room emits new live coordinates
    LaunchedEffect(problem.solverLiveLat, problem.solverLiveLng) {
        val sLat = problem.solverLiveLat
        val sLng = problem.solverLiveLng
        if (sLat != null && sLng != null && sLat != 0.0 && sLng != 0.0) {
            solverLat = sLat
            solverLng = sLng
        }
    }

    // Dialog States
    var showCancelDialog by remember { mutableStateOf(false) }
    var showSolverCancelDialog by remember { mutableStateOf(false) }
    var solverCancelReason by remember { mutableStateOf("") }
    var showDisputeDialog by remember { mutableStateOf(false) }
    var disputeReasonInput by remember { mutableStateOf("") }
    var isSubmittingDispute by remember { mutableStateOf(false) }
    var showExtraAmountDialog by remember { mutableStateOf(false) }
    var extraAmountInput by remember { mutableStateOf("") }
    var extraAmountNoteInput by remember { mutableStateOf("") }
    var isSubmittingExtraAmount by remember { mutableStateOf(false) }
    var showExtraAmountConfirmDialog by remember { mutableStateOf(false) }
    var extraAmountForGatewayPayment by remember { mutableStateOf<Double?>(null) }
    var showCompleteDialog by remember { mutableStateOf(false) }
    var showCompletionSummary by remember { mutableStateOf(false) }
    var ratingStars by remember { mutableIntStateOf(5) }
    var reviewComment by remember { mutableStateOf("") }
    var isSubmittingRating by remember { mutableStateOf(false) }

    // If the job is still in BROADCASTING stage, show the User Broadcasting & Mini-Bidding View
    if (status == "BROADCASTING") {
        UserJobBroadcastingScreen(
            problem = problem,
            viewModel = viewModel,
            onNavigateBack = onNavigateBack
        )
        return
    }

    // PHASE L: JOB COMPLETION SUMMARY SCREEN (Shown after rating confirm or when job is completed)
    if (showCompletionSummary || status == "JOB_COMPLETED" || status == "COMPLETED") {
        JobCompletionSummaryScreen(
            problem = problem,
            otherUser = otherUser,
            isUserRole = isUserRole,
            allPlatformSettings = allPlatformSettings,
            viewModel = viewModel,
            onNavigateBack = onNavigateBack
        )
        return
    }

    val arrivalRadiusMeters = allPlatformSettings.find { it.key == "instant_job_arrival_radius_meters" }?.value?.toDoubleOrNull() ?: 500.0
    val currentDistanceMeters = distanceKm * 1000.0

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SomadhanBg)
            .testTag("job_tracking_screen")
    ) {
        // 1. CENTER MAP VIEW
        JobTrackingMapView(
            userLat = userLat,
            userLng = userLng,
            solverLat = solverLat,
            solverLng = solverLng,
            status = status,
            isUserRole = isUserRole,
            modifier = Modifier.fillMaxSize()
        )

        // 2. TOP FLOATING BAR (Back Button + ETA Pill Card)
        val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = statusBarPadding + 10.dp, start = 14.dp, end = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Circular Back Button
            Surface(
                modifier = Modifier
                    .size(42.dp)
                    .shadow(elevation = 6.dp, shape = CircleShape)
                    .clickable { onNavigateBack() }
                    .testTag("job_tracking_back_button"),
                shape = CircleShape,
                color = Color.White
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "ফিরে যান",
                        tint = SomadhanTextPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // ETA Pill Card
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .shadow(elevation = 6.dp, shape = RoundedCornerShape(14.dp)),
                shape = RoundedCornerShape(14.dp),
                color = Color.White
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    val (etaTitle, etaSubtitle) = when (status) {
                        "ACCEPTED", "ON_WAY", "ON_THE_WAY", "SOLVER_ACCEPTED", "SOLVER_EN_ROUTE" -> {
                            Pair(
                                "পৌঁছাতে আনুমানিক ${DistanceUtil.toBengaliDigits(etaMinutes)} মিনিট",
                                "দূরত্ব ${DistanceUtil.toBengaliDigits(String.format("%.1f", distanceKm))} কিমি • ${problem.userAddress.ifBlank { "বসিলা মেইন রোড, ঢাকা" }}"
                            )
                        }
                        "ARRIVED" -> {
                            val solverName = problem.acceptedSolverName ?: otherUser?.name ?: "সলভার"
                            Pair(
                                "$solverName লোকেশনে পৌঁছে গেছেন",
                                "এখন — ${problem.userAddress.ifBlank { "বসিলা মেইন রোড, ঢাকা" }}"
                            )
                        }
                        "WORK_IN_PROGRESS", "IN_PROGRESS" -> {
                            Pair(
                                "কাজ চলছে",
                                "সমস্যা সমাধান প্রক্রিয়াধীন রয়েছে"
                            )
                        }
                        "JOB_COMPLETED", "COMPLETED" -> {
                            Pair(
                                "কাজ সম্পন্ন হয়েছে",
                                "পরিশোধ ও হিসাব নিষ্পত্তি সম্পন্ন"
                            )
                        }
                        else -> {
                            Pair(
                                "জরুরি কাজ ট্র্যাকিং",
                                problem.userAddress.ifBlank { "ঢাকা" }
                            )
                        }
                    }
                    Text(
                        text = etaTitle,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.5.sp,
                        color = SomadhanTextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = etaSubtitle,
                        fontSize = 11.sp,
                        color = SomadhanTextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // 3. RECENTER (🧭) FLOATING BUTTON
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 14.dp, bottom = 320.dp)
        ) {
            Surface(
                modifier = Modifier
                    .size(42.dp)
                    .shadow(elevation = 6.dp, shape = CircleShape)
                    .clickable {
                        Toast.makeText(context, "ম্যাপ সেন্টারে রিসেট করা হয়েছে", Toast.LENGTH_SHORT).show()
                    }
                    .testTag("recenter_map_button"),
                shape = CircleShape,
                color = Color.White
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Explore,
                        contentDescription = "রিসেন্টার ম্যাপ",
                        tint = SomadhanOrange,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }

        // 4. BOTTOM SHEET ACTION PANEL
        JobTrackingBottomSheet(
            problem = problem,
            otherUser = otherUser,
            isUserRole = isUserRole,
            status = status,
            allPlatformSettings = allPlatformSettings,
            viewModel = viewModel,
            modifier = Modifier.align(Alignment.BottomCenter),
            arrivalRadiusMeters = arrivalRadiusMeters,
            currentDistanceMeters = currentDistanceMeters,
            onChatClick = {
                onNavigate(Screen.Chat.createRoute(problem.id))
            },
            onDisputeClick = {
                disputeReasonInput = ""
                showDisputeDialog = true
            },
            onSolverArrived = {
                if (currentDistanceMeters <= arrivalRadiusMeters || solverLat == 0.0 || userLat == 0.0) {
                    viewModel.markSolverArrived(problem.id)
                } else {
                    Toast.makeText(
                        context,
                        "আপনি এখনো ক্লায়েন্টের লোকেশনের নির্দিষ্ট সীমার (${DistanceUtil.toBengaliDigits(arrivalRadiusMeters.toInt())} মি.) মধ্যে পৌঁছাননি (বর্তমান দূরত্ব: ${DistanceUtil.toBengaliDigits(String.format("%.0f", currentDistanceMeters))} মি.)।",
                        Toast.LENGTH_LONG
                    ).show()
                }
            },
            onSolverStartJob = {
                viewModel.markJobStarted(problem.id)
            },
            onSolverCancelJob = {
                showSolverCancelDialog = true
            },
            onSolverRequestExtraAmount = {
                extraAmountInput = ""
                extraAmountNoteInput = ""
                showExtraAmountDialog = true
            },
            onSolverRequestRelease = {
                viewModel.requestJobRelease(
                    problem = problem,
                    extraAmount = problem.confirmedExtraAmountTotal,
                    note = ""
                )
                Toast.makeText(context, "রিলিজের অনুরোধ পাঠানো হয়েছে 🚀", Toast.LENGTH_SHORT).show()
            },
            onSolverCompleteJob = {
                showCompleteDialog = true
            },
            onUserCancelJob = {
                showCancelDialog = true
            },
            onUserConfirmExtraAmount = {
                showExtraAmountConfirmDialog = true
            },
            onUserRejectExtraAmount = {
                viewModel.userRejectExtraAmount(problem)
            },
            onUserReleaseJob = {
                showCompleteDialog = true
            },
            onUserReviewDone = {
                showCompleteDialog = true
            },
            onReturnHome = {
                onNavigateBack()
            }
        )
    }

    // SOLVER EXTRA AMOUNT REQUEST DIALOG
    if (showExtraAmountDialog) {
        AlertDialog(
            onDismissRequest = { if (!isSubmittingExtraAmount) showExtraAmountDialog = false },
            title = {
                Text(
                    text = "➕ অতিরিক্ত এমাউন্ট রিকোয়েস্ট",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "কাজের অতিরিক্ত কোনো খরচ বা নতুন কাজের জন্য ক্লায়েন্টের কাছে অতিরিক্ত অর্থ অনুমোদন চান। ক্লায়েন্ট অনুমোদন করলে তা সর্বমোট বিলে যুক্ত হবে।",
                        fontSize = 12.5.sp,
                        color = SomadhanTextSecondary,
                        lineHeight = 17.sp
                    )

                    OutlinedTextField(
                        value = extraAmountInput,
                        onValueChange = { extraAmountInput = it.filter { ch -> ch.isDigit() } },
                        label = { Text("অতিরিক্ত টাকার পরিমাণ (৳)", fontSize = 12.5.sp) },
                        placeholder = { Text("যেমন: ৫০০", fontSize = 12.5.sp, color = SomadhanTextHint) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("extra_amount_input"),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SomadhanOrange,
                            unfocusedBorderColor = SomadhanBorder
                        )
                    )

                    OutlinedTextField(
                        value = extraAmountNoteInput,
                        onValueChange = { extraAmountNoteInput = it },
                        label = { Text("কারণ / বিবরণ (ঐচ্ছিক)", fontSize = 12.5.sp) },
                        placeholder = { Text("যেমন: অতিরিক্ত স্পেয়ার পার্টস কেনা হয়েছে", fontSize = 12.5.sp, color = SomadhanTextHint) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("extra_amount_note_input"),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SomadhanOrange,
                            unfocusedBorderColor = SomadhanBorder
                        ),
                        maxLines = 2
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val amt = extraAmountInput.toDoubleOrNull() ?: 0.0
                        if (amt <= 0.0) {
                            Toast.makeText(context, "সঠিক অতিরিক্ত টাকার পরিমাণ লিখুন", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        isSubmittingExtraAmount = true
                        viewModel.requestExtraAmount(
                            problem = problem,
                            amount = amt,
                            note = extraAmountNoteInput,
                            onSuccess = {
                                isSubmittingExtraAmount = false
                                showExtraAmountDialog = false
                                extraAmountInput = ""
                                extraAmountNoteInput = ""
                            },
                            onError = { err ->
                                isSubmittingExtraAmount = false
                                Toast.makeText(context, err, Toast.LENGTH_SHORT).show()
                            }
                        )
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                    enabled = !isSubmittingExtraAmount,
                    modifier = Modifier.testTag("submit_extra_amount_button")
                ) {
                    if (isSubmittingExtraAmount) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(16.dp))
                    } else {
                        Text("অনুরোধ পাঠান ➕", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showExtraAmountDialog = false },
                    enabled = !isSubmittingExtraAmount
                ) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    // USER CONFIRM EXTRA AMOUNT PAYMENT DIALOG (PHASE K.1)
    val pendingExtraAmt = problem.pendingExtraAmount ?: 0.0
    if (showExtraAmountConfirmDialog && pendingExtraAmt > 0.0) {
        val userBalance = currentUser?.balance ?: 0.0
        ExtraAmountPaymentConfirmationDialog(
            extraAmount = pendingExtraAmt,
            note = problem.pendingExtraAmountNote,
            walletBalance = userBalance,
            onProceed = {
                showExtraAmountConfirmDialog = false
                if (userBalance >= pendingExtraAmt) {
                    // সরাসরি ওয়ালেট থেকে সম্পূর্ণ পরিশোধ
                    viewModel.userConfirmExtraAmountPaid(
                        problem = problem,
                        walletDeducted = pendingExtraAmt,
                        onSuccess = {
                            Toast.makeText(context, "অতিরিক্ত বিল সফলভাবে ওয়ালেট থেকে কনফার্ম করা হয়েছে! ✅", Toast.LENGTH_SHORT).show()
                        },
                        onError = { err ->
                            Toast.makeText(context, err, Toast.LENGTH_SHORT).show()
                        }
                    )
                } else {
                    // MerchantPaymentDialog খোলো, amount = pendingExtra - userBalance
                    extraAmountForGatewayPayment = (pendingExtraAmt - userBalance).coerceAtLeast(0.0)
                }
            },
            onDismiss = {
                showExtraAmountConfirmDialog = false
            }
        )
    }

    // MERCHANT PAYMENT GATEWAY DIALOG FOR EXTRA AMOUNT (PHASE K.1)
    if (extraAmountForGatewayPayment != null) {
        val payableAmount = extraAmountForGatewayPayment!!
        val userBalance = currentUser?.balance ?: 0.0
        val walletDeduction = if (userBalance > 0) userBalance.coerceAtMost(pendingExtraAmt) else 0.0
        MerchantPaymentDialog(
            amount = payableAmount,
            problemTitle = "অতিরিক্ত বিল: ${problem.title.ifBlank { "জরুরি সমাধান" }}",
            solverName = problem.acceptedSolverName ?: otherUser?.name ?: "দক্ষ সমাধানকারী",
            onPaymentSuccess = {
                extraAmountForGatewayPayment = null
                viewModel.userConfirmExtraAmountPaid(
                    problem = problem,
                    walletDeducted = walletDeduction,
                    onSuccess = {
                        Toast.makeText(context, "পেমেন্ট সম্পন্ন ও অতিরিক্ত বিল কনফার্ম করা হয়েছে! ✅", Toast.LENGTH_SHORT).show()
                    },
                    onError = { err ->
                        Toast.makeText(context, err, Toast.LENGTH_SHORT).show()
                    }
                )
            },
            onDismissRequest = {
                extraAmountForGatewayPayment = null
            }
        )
    }

    // CANCEL CONFIRMATION DIALOG (FOR USER)
    if (showCancelDialog) {
        AlertDialog(
            onDismissRequest = { showCancelDialog = false },
            title = {
                Text(
                    text = "কাজটি বাতিল করতে চান?",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            },
            text = {
                Text(
                    text = "আপনি কি নিশ্চিত যে এই কাজটি বাতিল করতে চান? অর্থ আপনার ওয়ালেটে রিফান্ড করা হবে এবং বিড তালিকা থেকে পুনরায় অন্য সমাধানকারী বেছে নিতে পারবেন।",
                    fontSize = 13.5.sp,
                    color = SomadhanTextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showCancelDialog = false
                        val acceptedBid = allBids.find {
                            it.id == problem.acceptedBidId || (it.problemId == problem.id && it.solverId == problem.acceptedSolverId)
                        } ?: BidEntity(
                            id = problem.acceptedBidId ?: "BID_${problem.id}_${problem.acceptedSolverId ?: ""}",
                            problemId = problem.id,
                            solverId = problem.acceptedSolverId ?: "",
                            solverName = problem.acceptedSolverName ?: "সলভার",
                            solverPhone = "",
                            amount = problem.acceptedAmount ?: 0.0,
                            message = "",
                            estimatedTime = "",
                            status = "ACCEPTED"
                        )
                        viewModel.solverCancelAcceptedJob(problem, acceptedBid) {
                            // Status is reverted to BROADCASTING, which automatically switches JobTrackingScreen to UserJobBroadcastingScreen (Phase C)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanError)
                ) {
                    Text("হ্যাঁ, বাতিল করুন", color = Color.White, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showCancelDialog = false }) {
                    Text("না", color = SomadhanTextSecondary)
                }
            }
        )
    }

    // USER RAISE DISPUTE DIALOG
    if (showDisputeDialog) {
        AlertDialog(
            onDismissRequest = {
                if (!isSubmittingDispute) {
                    showDisputeDialog = false
                    disputeReasonInput = ""
                }
            },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Flag, contentDescription = null, tint = SomadhanOrange, modifier = Modifier.size(22.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "বিরোধ (Dispute) উত্থাপন",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = SomadhanTextPrimary
                    )
                }
            },
            text = {
                Column {
                    Text(
                        text = "কাজে কোনো অসঙ্গতি থাকলে আপনি বিরোধ উত্থাপন করতে পারেন। এর মাধ্যমে সমস্যাটির ওপর একটি বিরোধ (Dispute) প্রক্রিয়া শুরু হবে এবং সমাধানকারীর সাথে বিরোধ নিয়ে চ্যাট শুরু হবে। প্রয়োজনে চ্যাটে অ্যাডমিনও সহায়তা করতে পারবেন।",
                        fontSize = 13.sp,
                        color = SomadhanTextSecondary,
                        lineHeight = 18.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = disputeReasonInput,
                        onValueChange = { disputeReasonInput = it },
                        label = { Text("বিরোধের কারণ ও বিস্তারিত বিবরণ *") },
                        placeholder = { Text("যেমন: কাজটি সম্পূর্ণ হয়নি বা চুক্তিবহির্ভূত কাজ করা হয়েছে...") },
                        maxLines = 4,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SomadhanOrange,
                            unfocusedBorderColor = SomadhanBorder,
                            focusedContainerColor = SomadhanBg,
                            unfocusedContainerColor = SomadhanCardBg
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("dispute_reason_input")
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (disputeReasonInput.isNotBlank()) {
                            isSubmittingDispute = true
                            viewModel.raiseDispute(
                                problem = problem,
                                reason = disputeReasonInput.trim(),
                                onSuccess = {
                                    isSubmittingDispute = false
                                    showDisputeDialog = false
                                    disputeReasonInput = ""
                                    onNavigate(Screen.Chat.createRoute(problem.id))
                                },
                                onError = { err ->
                                    isSubmittingDispute = false
                                    Toast.makeText(context, err, Toast.LENGTH_SHORT).show()
                                }
                            )
                        }
                    },
                    enabled = !isSubmittingDispute && disputeReasonInput.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                    modifier = Modifier.testTag("submit_dispute_button")
                ) {
                    if (isSubmittingDispute) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    Text("বিরোধ চালু ও চ্যাটে যান")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDisputeDialog = false
                        disputeReasonInput = ""
                    },
                    enabled = !isSubmittingDispute
                ) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    // CANCEL CONFIRMATION DIALOG (FOR SOLVER)
    if (showSolverCancelDialog) {
        AlertDialog(
            onDismissRequest = { showSolverCancelDialog = false },
            title = {
                Text(
                    text = "কাজটি বাতিল করতে চান?",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "গৃহীত কাজ বাতিল করলে গ্রাহকের ওয়ালেটে অর্থ রিফান্ড হবে এবং পোস্টটি পুনরায় ওপেন হবে। বাতিলের কারণ উল্লেখ করুন:",
                        fontSize = 13.sp,
                        color = SomadhanTextSecondary
                    )
                    OutlinedTextField(
                        value = solverCancelReason,
                        onValueChange = { solverCancelReason = it },
                        placeholder = { Text("বাতিলের কারণ (যেমন: যানজট বা জরুরি সমস্যা)", fontSize = 12.5.sp, color = SomadhanTextHint) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SomadhanOrange,
                            unfocusedBorderColor = SomadhanBorder
                        ),
                        maxLines = 2
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSolverCancelDialog = false
                        viewModel.solverCancelAcceptedJob(
                            problem = problem,
                            reason = solverCancelReason.ifBlank { "সমাধানকারী কর্তৃক জরুরি বাতিল" },
                            onSuccess = {
                                onNavigateBack()
                            }
                        )
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanError)
                ) {
                    Text("কাজ বাতিল করুন", color = Color.White, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showSolverCancelDialog = false }) {
                    Text("না", color = SomadhanTextSecondary)
                }
            }
        )
    }

    // COMPLETION & RATING DIALOG
    if (showCompleteDialog) {
        AlertDialog(
            onDismissRequest = { if (!isSubmittingRating) showCompleteDialog = false },
            title = {
                Text(
                    text = if (isUserRole) "কাজের রেটিং ও রিভিউ দিন" else "কাজ সম্পন্ন নিশ্চিতকরণ",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = if (isUserRole)
                            "সলভারের সেবার মান কেমন ছিল? আপনার মতামত দিন:"
                        else
                            "কাজটি কি সম্পূর্ণ শেষ হয়েছে? নিশ্চিত করলে পেমেন্ট ও রেপুটেশন নিষ্পন্ন হবে।",
                        fontSize = 13.sp,
                        color = SomadhanTextSecondary,
                        textAlign = TextAlign.Center
                    )

                    // 5-Star Rating Selector
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 6.dp)
                    ) {
                        (1..5).forEach { star ->
                            IconButton(
                                onClick = { ratingStars = star },
                                modifier = Modifier.size(38.dp)
                            ) {
                                Icon(
                                    imageVector = if (star <= ratingStars) Icons.Default.Star else Icons.Default.StarOutline,
                                    contentDescription = "$star তারা",
                                    tint = SomadhanOrange,
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                        }
                    }

                    // Optional Review Comment Field
                    OutlinedTextField(
                        value = reviewComment,
                        onValueChange = { reviewComment = it },
                        placeholder = { Text("মতামত লিখুন (ঐচ্ছিক)", fontSize = 12.5.sp, color = SomadhanTextHint) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SomadhanOrange,
                            unfocusedBorderColor = SomadhanBorder
                        ),
                        maxLines = 3
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        isSubmittingRating = true
                        viewModel.completeInstantJob(
                            problem = problem,
                            stars = ratingStars,
                            reviewComment = reviewComment.ifBlank { "চমৎকার ও দ্রুত জরুরি সমাধান।" }
                        ) {
                            isSubmittingRating = false
                            showCompleteDialog = false
                            showCompletionSummary = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanSuccess),
                    enabled = !isSubmittingRating,
                    modifier = Modifier.testTag("confirm_completion_button")
                ) {
                    if (isSubmittingRating) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(16.dp))
                    } else {
                        Text("নিশ্চিত করুন ✅", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showCompleteDialog = false },
                    enabled = !isSubmittingRating
                ) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }
}

/**
 * JobTrackingMapView: Renders GoogleMap with fallback Custom Map Graphics.
 */
@Composable
fun JobTrackingMapView(
    userLat: Double,
    userLng: Double,
    solverLat: Double,
    solverLng: Double,
    status: String,
    isUserRole: Boolean,
    modifier: Modifier = Modifier
) {
    val userLatLng = remember(userLat, userLng) { LatLng(userLat, userLng) }
    val solverLatLng = remember(solverLat, solverLng) { LatLng(solverLat, solverLng) }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(
            LatLng((userLat + solverLat) / 2.0, (userLng + solverLng) / 2.0),
            14.5f
        )
    }

    LaunchedEffect(userLatLng, solverLatLng) {
        try {
            val bounds = LatLngBounds.builder()
                .include(userLatLng)
                .include(solverLatLng)
                .build()
            cameraPositionState.animate(CameraUpdateFactory.newLatLngBounds(bounds, 120))
        } catch (_: Exception) {
            cameraPositionState.position = CameraPosition.fromLatLngZoom(
                LatLng((userLat + solverLat) / 2.0, (userLng + solverLng) / 2.0),
                14.5f
            )
        }
    }

    val isMapsApiKeyConfigured = remember {
        val key = com.example.BuildConfig.MAPS_API_KEY
        key.isNotBlank() &&
            !key.equals("YOUR_MAPS_API_KEY", ignoreCase = true) &&
            !key.startsWith("YOUR_", ignoreCase = true) &&
            !key.startsWith("AIzaSyDummy", ignoreCase = true)
    }

    Box(modifier = modifier) {
        // Fallback Canvas Street Grid & Interactive Map Canvas
        JobTrackingCanvasFallback(
            status = status,
            modifier = Modifier.fillMaxSize()
        )

        // Google Map Composable Layer (Rendered only when valid Maps API key is configured)
        if (isMapsApiKeyConfigured) {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                properties = MapProperties(isMyLocationEnabled = false),
                uiSettings = MapUiSettings(
                    zoomControlsEnabled = false,
                    compassEnabled = false,
                    mapToolbarEnabled = false
                )
            ) {
                // User Pin (🏠)
                Marker(
                    state = MarkerState(position = userLatLng),
                    title = "ইউজারের লোকেশন (গন্তব্য)",
                    snippet = "কাজের অবস্থান"
                )

                // Solver Pin (🔧)
                Marker(
                    state = MarkerState(position = solverLatLng),
                    title = "সলভারের লাইভ অবস্থান",
                    snippet = if (status == "ARRIVED" || status == "WORK_IN_PROGRESS" || status == "JOB_COMPLETED")
                        "পৌঁছে গেছেন" else "আসছেন"
                )

                // Polyline between them
                if (status != "WORK_IN_PROGRESS" && status != "JOB_COMPLETED") {
                    Polyline(
                        points = listOf(solverLatLng, userLatLng),
                        color = SomadhanOrange,
                        width = 8f
                    )
                }
            }
        }
    }
}

/**
 * JobTrackingCanvasFallback: Beautiful illustrated street grid matching the mockup design.
 */
@Composable
fun JobTrackingCanvasFallback(
    status: String,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseRadius by infiniteTransition.animateFloat(
        initialValue = 20f,
        targetValue = 65f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseRadius"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Background subtle map hue
        drawRect(color = Color(0xFFE7EBE5))

        // Grid lines
        val gridSpacing = 70f
        var x = 0f
        while (x < w) {
            drawLine(
                color = Color(0xFFDFE4DD),
                start = Offset(x, 0f),
                end = Offset(x, h),
                strokeWidth = 2f
            )
            x += gridSpacing
        }

        var y = 0f
        while (y < h) {
            drawLine(
                color = Color(0xFFDFE4DD),
                start = Offset(0f, y),
                end = Offset(w, y),
                strokeWidth = 2f
            )
            y += gridSpacing
        }

        // Main arterial road
        drawLine(
            color = Color(0xFFFFFFFF),
            start = Offset(w * 0.2f, h * 0.1f),
            end = Offset(w * 0.7f, h * 0.85f),
            strokeWidth = 24f,
            cap = StrokeCap.Round
        )

        // Route Line from Solver (top right) to User (bottom left)
        val userX = w * 0.30f
        val userY = h * 0.42f
        val solverX = if (status == "ARRIVED" || status == "WORK_IN_PROGRESS" || status == "JOB_COMPLETED")
            userX + 20f else w * 0.65f
        val solverY = if (status == "ARRIVED" || status == "WORK_IN_PROGRESS" || status == "JOB_COMPLETED")
            userY - 15f else h * 0.25f

        // Pulsing Circle at User Pin
        drawCircle(
            color = SomadhanOrange.copy(alpha = 0.12f),
            radius = pulseRadius * 1.5f,
            center = Offset(userX, userY)
        )
        drawCircle(
            color = SomadhanOrange.copy(alpha = 0.35f),
            radius = pulseRadius * 1.5f,
            center = Offset(userX, userY),
            style = Stroke(width = 2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f)))
        )

        // Route Polyline
        if (status != "WORK_IN_PROGRESS" && status != "JOB_COMPLETED") {
            drawLine(
                color = SomadhanOrange,
                start = Offset(solverX, solverY),
                end = Offset(userX, userY),
                strokeWidth = 6f,
                cap = StrokeCap.Round,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(15f, 12f))
            )
        }
    }
}

/**
 * JobTrackingBottomSheet: Exactly matches the mockup specification.
 */
@Composable
fun JobTrackingBottomSheet(
    problem: ProblemEntity,
    otherUser: UserEntity?,
    isUserRole: Boolean,
    status: String,
    allPlatformSettings: List<PlatformSettingEntity> = emptyList(),
    viewModel: SomadhanViewModel? = null,
    modifier: Modifier = Modifier,
    arrivalRadiusMeters: Double = 500.0,
    currentDistanceMeters: Double = 0.0,
    onChatClick: () -> Unit,
    onDisputeClick: () -> Unit,
    onSolverArrived: () -> Unit,
    onSolverStartJob: () -> Unit,
    onSolverCancelJob: () -> Unit,
    onSolverRequestExtraAmount: () -> Unit,
    onSolverRequestRelease: () -> Unit,
    onSolverCompleteJob: () -> Unit,
    onUserCancelJob: () -> Unit,
    onUserConfirmExtraAmount: () -> Unit,
    onUserRejectExtraAmount: () -> Unit,
    onUserReleaseJob: () -> Unit,
    onUserReviewDone: () -> Unit,
    onReturnHome: () -> Unit
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 16.dp, shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 14.dp)
        ) {
            // Grabber handle
            Box(
                modifier = Modifier
                    .size(width = 38.dp, height = 4.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(SomadhanBorder)
                    .align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 1. Status Badge & Dispute Link
            val (badgeBg, badgeTextColor, badgeText) = when (status) {
                "ACCEPTED", "ON_WAY", "ON_THE_WAY", "SOLVER_ACCEPTED", "SOLVER_EN_ROUTE" ->
                    Triple(SomadhanInfoLight, SomadhanInfo, "১. আসছেন")
                "ARRIVED" ->
                    Triple(SomadhanOrangeContainer, SomadhanOrangePressed, "২. পৌঁছে গেছেন")
                "WORK_IN_PROGRESS", "IN_PROGRESS" ->
                    Triple(SomadhanInfoLight, SomadhanInfo, "৩. কাজ চলছে")
                "JOB_COMPLETED", "COMPLETED" ->
                    Triple(SomadhanSuccessLight, SomadhanSuccess, "৪. সম্পন্ন")
                else ->
                    Triple(SomadhanInfoLight, SomadhanInfo, "চলমান")
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = badgeBg
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(badgeTextColor)
                        )
                        Text(
                            text = badgeText,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = badgeTextColor
                        )
                    }
                }

                // Dispute button in top right of bottom sheet - navigates to Chat where dispute flow exists
                if (status != "JOB_COMPLETED" && status != "COMPLETED") {
                    TextButton(
                        onClick = onDisputeClick,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("dispute_action_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = null,
                            tint = SomadhanError,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "ডিসপিউট",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = SomadhanError
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 2. 4-Step Horizontal Stepper Timeline (Onway -> Arrived -> In Progress -> Done)
            val currentStepIdx = when (status) {
                "ACCEPTED", "ON_WAY", "ON_THE_WAY", "SOLVER_ACCEPTED", "SOLVER_EN_ROUTE" -> 1
                "ARRIVED" -> 2
                "WORK_IN_PROGRESS", "IN_PROGRESS" -> 3
                "JOB_COMPLETED", "COMPLETED" -> 4
                else -> 1
            }
            TrackingProgressStepper(currentStepIdx = currentStepIdx)

            Spacer(modifier = Modifier.height(14.dp))

            // 3. Other Party Profile Row (Chat Button Only)
            val displayName = if (isUserRole) {
                problem.acceptedSolverName ?: otherUser?.name ?: "দক্ষ সমাধানকারী"
            } else {
                problem.userName.ifBlank { otherUser?.name ?: "সম্মানিত সেবাগ্রহীতা" }
            }

            val metaText = if (isUserRole) {
                "${problem.categoryName.ifBlank { "বিশেষজ্ঞ" }} • ${otherUser?.reputationScore?.let { String.format("%.1f", it) } ?: "৫.০"} ⭐ রেটিং"
            } else {
                problem.userAddress.ifBlank { "বসিলা মেইন রোড, মোহাম্মদপুর, ঢাকা" }
            }

            val initialChar = displayName.trim().take(1).ifBlank { "স" }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Avatar circle
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(SomadhanOrangeLight),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = initialChar,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        color = SomadhanOrangePressed
                    )
                }

                // Name & Meta
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = displayName,
                        fontSize = 14.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = SomadhanTextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = metaText,
                        fontSize = 11.5.sp,
                        color = SomadhanTextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Chat Action Button (💬) -> navigates to Chat screen
                Surface(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .border(1.dp, SomadhanBorder, CircleShape)
                        .clickable { onChatClick() }
                        .testTag("chat_action_button"),
                    color = SomadhanSurfaceVariant,
                    shape = CircleShape
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Chat,
                            contentDescription = "মেসেজ পাঠান",
                            tint = SomadhanInfo,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 4. Problem Brief Card
            val baseAmount = (problem.acceptedAmount ?: problem.maxBudget ?: problem.minBudget ?: 0.0).toInt()
            val confirmedExtra = problem.confirmedExtraAmountTotal.toInt()
            val totalGross = baseAmount + confirmedExtra
            val pendingExtra = problem.pendingExtraAmount ?: 0.0
            val hasPendingExtra = pendingExtra > 0.0

            var commissionBreakdown by remember(problem.id, baseAmount, confirmedExtra, problem.appliedCommissionRate) {
                mutableStateOf<SomadhanRepository.CommissionBreakdown?>(null)
            }

            LaunchedEffect(problem.id, baseAmount, confirmedExtra, problem.appliedCommissionRate) {
                val sId = problem.acceptedSolverId ?: ""
                if (viewModel != null) {
                    commissionBreakdown = viewModel.previewCommissionBreakdown(
                        problem = problem,
                        solverId = sId,
                        baseAmount = baseAmount.toDouble(),
                        extraAmount = confirmedExtra.toDouble()
                    )
                }
            }

            val defaultCommissionRate = allPlatformSettings.find { it.key == "commission_percent" }?.value?.toDoubleOrNull() ?: 10.0
            val solverCommissionRate = problem.appliedCommissionRate ?: defaultCommissionRate
            val fallbackPlatformFee = (totalGross * solverCommissionRate) / 100.0
            val fallbackNetSolverAmount = (totalGross - fallbackPlatformFee).coerceAtLeast(0.0)

            val netSolverAmount = commissionBreakdown?.netAmount ?: fallbackNetSolverAmount
            val baseCommission = commissionBreakdown?.baseCommission ?: ((baseAmount * solverCommissionRate) / 100.0)
            val extraCommission = commissionBreakdown?.extraCommission ?: ((confirmedExtra * solverCommissionRate) / 100.0)
            val totalCommission = commissionBreakdown?.totalCommission ?: fallbackPlatformFee
            val wasFreeQuota = commissionBreakdown?.wasFreeQuotaJob ?: (solverCommissionRate == 0.0)

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SomadhanCardBg,
                border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanDivider),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = problem.title.ifBlank { "জরুরি সমস্যা সমাধান" },
                            fontSize = 12.5.sp,
                            color = SomadhanTextPrimary,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.weight(1f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        if (!isUserRole) {
                            // Solver View: Show Net Earnings as Primary Figure (Phase M.3 & N.2)
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "৳ ${DistanceUtil.toBengaliDigits(netSolverAmount.toInt())}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = SomadhanSuccess
                                )
                                Text(
                                    text = if (confirmedExtra > 0) {
                                        if (wasFreeQuota) {
                                            "ফ্রি কোটা মূল বিড + অতিরিক্তের কমিশন ৳${DistanceUtil.toBengaliDigits(extraCommission.toInt())} (ছাড়সহ)"
                                        } else {
                                            "মূল বিডের কমিশন ৳${DistanceUtil.toBengaliDigits(baseCommission.toInt())} + অতিরিক্তের কমিশন ৳${DistanceUtil.toBengaliDigits(extraCommission.toInt())} (ছাড়সহ)"
                                        }
                                    } else if (wasFreeQuota) {
                                        "ফ্রি কোটা (০% কমিশন)"
                                    } else {
                                        "কমিশন ৳${DistanceUtil.toBengaliDigits(baseCommission.toInt())} বাদে"
                                    },
                                    fontSize = 10.5.sp,
                                    color = SomadhanTextHint
                                )
                            }
                        } else {
                            // User View: Total gross amount
                            Text(
                                text = "৳ ${DistanceUtil.toBengaliDigits(totalGross)}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.5.sp,
                                color = SomadhanOrangePressed
                            )
                        }
                    }

                    if (!isUserRole) {
                        if (confirmedExtra > 0) {
                            Text(
                                text = "মূল চুক্তি: ৳${DistanceUtil.toBengaliDigits(baseAmount)} + অতিরিক্ত: ৳${DistanceUtil.toBengaliDigits(confirmedExtra)} (মোট বিল ৳${DistanceUtil.toBengaliDigits(totalGross)})",
                                fontSize = 11.sp,
                                color = SomadhanTextSecondary
                            )
                        } else {
                            Text(
                                text = "গ্রাহক পরিশোধিত মোট বিল: ৳${DistanceUtil.toBengaliDigits(totalGross)}",
                                fontSize = 11.sp,
                                color = SomadhanTextSecondary
                            )
                        }
                    } else if (confirmedExtra > 0) {
                        Text(
                            text = "মূল চুক্তি: ৳${DistanceUtil.toBengaliDigits(baseAmount)} + অনুমোদিত অতিরিক্ত: ৳${DistanceUtil.toBengaliDigits(confirmedExtra)}",
                            fontSize = 11.sp,
                            color = SomadhanTextSecondary
                        )
                    }
                }
            }

            // Notice for Solver when extra amount is waiting for client approval
            if (!isUserRole && hasPendingExtra) {
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = SomadhanOrangeContainer.copy(alpha = 0.5f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanOrangeLight),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "অতিরিক্ত বিল অনুরোধ পাঠানো হয়েছে: ৳${DistanceUtil.toBengaliDigits(pendingExtra.toInt())} (ক্লায়েন্ট অনুমোদনের অপেক্ষায়)",
                            fontSize = 11.5.sp,
                            color = SomadhanOrangePressed,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 5. Role-Specific Action CTA Buttons
            if (status == "JOB_COMPLETED" || status == "COMPLETED") {
                // Completed Stage Summary & Action
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(5) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = SomadhanOrange,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (isUserRole) "৳${DistanceUtil.toBengaliDigits(totalGross)}" else "৳${DistanceUtil.toBengaliDigits(netSolverAmount.toInt())}",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isUserRole) SomadhanTextPrimary else SomadhanSuccess
                    )
                    Text(
                        text = if (isUserRole) "পরিশোধ সম্পন্ন" else if (wasFreeQuota && confirmedExtra == 0) "আপনার নিট আয় (০% ফ্রি কোটা)" else if (confirmedExtra > 0) "আপনার নিট আয় (মূল ও অতিরিক্তের কমিশন বাদে)" else "আপনার নিট আয় (কমিশন ৳${DistanceUtil.toBengaliDigits(totalCommission.toInt())} বাদে)",
                        fontSize = 11.5.sp,
                        color = SomadhanTextSecondary
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    if (isUserRole) {
                        Button(
                            onClick = onUserReviewDone,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("user_review_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = SomadhanInfo)
                        ) {
                            Text("রিভিউ জমা দিন", fontSize = 14.5.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    } else {
                        Button(
                            onClick = onReturnHome,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("solver_home_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = SomadhanInfo)
                        ) {
                            Text("হোমে ফিরে যান", fontSize = 14.5.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            } else if (!isUserRole) {
                // SOLVER CTA BUTTONS
                when (status) {
                    "ACCEPTED", "ON_WAY", "ON_THE_WAY", "SOLVER_ACCEPTED", "SOLVER_EN_ROUTE" -> {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = onSolverCancelJob,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("solver_cancel_job_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = SomadhanError),
                                border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanBorder)
                            ) {
                                Text("বাতিল", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                            }
                            Button(
                                onClick = onSolverArrived,
                                modifier = Modifier
                                    .weight(1.5f)
                                    .height(50.dp)
                                    .testTag("solver_arrived_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange)
                            ) {
                                Text("পৌঁছে গেছি 📍", fontSize = 14.5.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            }
                        }
                    }
                    "ARRIVED" -> {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = onSolverCancelJob,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("solver_cancel_job_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = SomadhanError),
                                border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanBorder)
                            ) {
                                Text("বাতিল", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                            }
                            Button(
                                onClick = onSolverStartJob,
                                modifier = Modifier
                                    .weight(1.5f)
                                    .height(50.dp)
                                    .testTag("solver_start_job_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange)
                            ) {
                                Text("কাজ শুরু করুন ⚡", fontSize = 14.5.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            }
                        }
                    }
                    "WORK_IN_PROGRESS", "IN_PROGRESS" -> {
                        val hasReleaseReq = problem.hasReleaseRequest

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // Top Row: [বাতিল] (if release requested, hide extra amount button and show cancel full width)
                            if (hasReleaseReq) {
                                OutlinedButton(
                                    onClick = onSolverCancelJob,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("solver_cancel_job_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = SomadhanError),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanBorder)
                                ) {
                                    Text("বাতিল", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                }
                            } else {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = onSolverCancelJob,
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .testTag("solver_cancel_job_button"),
                                        shape = RoundedCornerShape(14.dp),
                                        colors = ButtonDefaults.outlinedButtonColors(contentColor = SomadhanError),
                                        border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanBorder)
                                    ) {
                                        Text("বাতিল", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                    }

                                    Button(
                                        onClick = onSolverRequestExtraAmount,
                                        enabled = !hasPendingExtra,
                                        modifier = Modifier
                                            .weight(1.4f)
                                            .height(48.dp)
                                            .testTag("solver_extra_amount_button"),
                                        shape = RoundedCornerShape(14.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = SomadhanOrange,
                                            disabledContainerColor = SomadhanOrangeLight
                                        )
                                    ) {
                                        Text(
                                            text = if (hasPendingExtra) "অপেক্ষমান…" else "➕ অতিরিক্ত এমাউন্ট",
                                            fontSize = 13.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (hasPendingExtra) SomadhanOrangePressed else Color.White
                                        )
                                    }
                                }
                            }

                            // Bottom Full-Width Button: [রিলিজ রিকোয়েস্ট]
                            Button(
                                onClick = onSolverRequestRelease,
                                enabled = !hasReleaseReq,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("solver_release_request_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = SomadhanSuccess,
                                    disabledContainerColor = Color(0xFFDCFCE7)
                                )
                            ) {
                                Text(
                                    text = if (hasReleaseReq) "রিলিজ অনুরোধ পাঠানো হয়েছে (অপেক্ষমান...)" else "রিলিজ রিকোয়েস্ট 🚀",
                                    fontSize = 14.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (hasReleaseReq) SomadhanSuccess else Color.White
                                )
                            }
                        }
                    }
                }
            } else {
                // USER CTA BUTTONS
                when (status) {
                    "ACCEPTED", "ON_WAY", "ON_THE_WAY", "SOLVER_ACCEPTED", "SOLVER_EN_ROUTE" -> {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = onDisputeClick,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("user_dispute_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = SomadhanError)
                            ) {
                                Text("ডিসপিউট", fontSize = 14.5.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            }
                        }
                    }
                    "ARRIVED" -> {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = SomadhanSuccessLight,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "সলভার লোকেশনে পৌঁছে গেছেন 📍",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SomadhanSuccess,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 10.dp)
                                )
                            }
                            Button(
                                onClick = onDisputeClick,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("user_dispute_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = SomadhanError)
                            ) {
                                Text("ডিসপিউট", fontSize = 14.5.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            }
                        }
                    }
                    "WORK_IN_PROGRESS", "IN_PROGRESS" -> {
                        val hasReleaseReq = problem.hasReleaseRequest

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // If solver requested extra amount, show Approval Card
                            if (hasPendingExtra) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = SomadhanOrangeContainer.copy(alpha = 0.6f),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanOrangeLight),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "অতিরিক্ত বিল অনুরোধ",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 13.sp,
                                                color = SomadhanTextPrimary
                                            )
                                            Text(
                                                text = "৳${DistanceUtil.toBengaliDigits(pendingExtra.toInt())}",
                                                fontWeight = FontWeight.ExtraBold,
                                                fontSize = 15.sp,
                                                color = SomadhanOrangePressed
                                            )
                                        }

                                        if (!problem.pendingExtraAmountNote.isNullOrBlank()) {
                                            Text(
                                                text = "নোট: ${problem.pendingExtraAmountNote}",
                                                fontSize = 11.5.sp,
                                                color = SomadhanTextSecondary
                                            )
                                        }

                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            OutlinedButton(
                                                onClick = onUserRejectExtraAmount,
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .height(40.dp)
                                                    .testTag("reject_extra_amount_button"),
                                                shape = RoundedCornerShape(10.dp),
                                                colors = ButtonDefaults.outlinedButtonColors(contentColor = SomadhanError),
                                                border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanBorder)
                                            ) {
                                                Text("বাতিল", fontSize = 12.5.sp, fontWeight = FontWeight.Bold)
                                            }

                                            Button(
                                                onClick = onUserConfirmExtraAmount,
                                                modifier = Modifier
                                                    .weight(1.2f)
                                                    .height(40.dp)
                                                    .testTag("confirm_extra_amount_button"),
                                                shape = RoundedCornerShape(10.dp),
                                                colors = ButtonDefaults.buttonColors(containerColor = SomadhanSuccess)
                                            ) {
                                                Text("কনফার্ম ✅", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                            }
                                        }
                                    }
                                }
                            }

                            // Main Action Row (Dispute on Left, and Right action: Release or In Progress badge)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Button(
                                    onClick = onDisputeClick,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("user_dispute_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanError)
                                ) {
                                    Text("ডিসপিউট", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                }

                                if (hasReleaseReq && !hasPendingExtra) {
                                    Button(
                                        onClick = onUserReleaseJob,
                                        modifier = Modifier
                                            .weight(1.4f)
                                            .height(48.dp)
                                            .testTag("user_confirm_release_button"),
                                        shape = RoundedCornerShape(14.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = SomadhanSuccess)
                                    ) {
                                        Text("রিলিজ ও সম্পন্ন করুন ✅", fontSize = 13.5.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                    }
                                } else if (hasReleaseReq && hasPendingExtra) {
                                    Surface(
                                        modifier = Modifier
                                            .weight(1.4f)
                                            .height(48.dp)
                                            .testTag("user_release_blocked_surface"),
                                        shape = RoundedCornerShape(14.dp),
                                        color = Color(0xFFF1F5F9),
                                        border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanBorder)
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier.padding(horizontal = 6.dp)
                                        ) {
                                            Text(
                                                text = "অতিরিক্ত বিল অনুমোদন করার পর রিলিজ করতে পারবেন",
                                                fontSize = 10.5.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = SomadhanTextHint,
                                                textAlign = TextAlign.Center,
                                                lineHeight = 13.sp
                                            )
                                        }
                                    }
                                } else {
                                    Surface(
                                        modifier = Modifier
                                            .weight(1.4f)
                                            .height(48.dp),
                                        shape = RoundedCornerShape(14.dp),
                                        color = SomadhanInfoLight
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text("কাজ চলছে...", fontSize = 13.5.sp, fontWeight = FontWeight.Bold, color = SomadhanInfo)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * 4-Step Progress Stepper matching mockup.
 * Stages: ১. আসছেন -> ২. পৌঁছে গেছেন -> ৩. কাজ চলছে -> ৪. সম্পন্ন
 */
@Composable
fun TrackingProgressStepper(currentStepIdx: Int) {
    val steps = listOf("১. আসছেন", "২. পৌঁছে গেছেন", "৩. কাজ চলছে", "৪. সম্পন্ন")

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            steps.forEachIndexed { index, _ ->
                val stepNumber = index + 1
                val isDone = stepNumber < currentStepIdx
                val isCurrent = stepNumber == currentStepIdx

                val circleColor = when {
                    isDone -> SomadhanSuccess
                    isCurrent -> SomadhanOrange
                    else -> SomadhanDivider
                }

                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(circleColor),
                    contentAlignment = Alignment.Center
                ) {
                    if (isDone) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(14.dp)
                        )
                    } else {
                        Text(
                            text = DistanceUtil.toBengaliDigits(stepNumber),
                            color = if (isCurrent) Color.White else SomadhanTextSecondary,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                if (index < steps.size - 1) {
                    val lineDone = (index + 1) < currentStepIdx
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(2.5.dp)
                            .background(if (lineDone) SomadhanSuccess else SomadhanDivider)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            steps.forEachIndexed { index, title ->
                val stepNumber = index + 1
                val isDone = stepNumber < currentStepIdx
                val isCurrent = stepNumber == currentStepIdx
                val textColor = when {
                    isDone -> SomadhanSuccess
                    isCurrent -> SomadhanOrange
                    else -> SomadhanTextSecondary
                }
                Text(
                    text = title,
                    fontSize = 10.5.sp,
                    fontWeight = if (isCurrent || isDone) FontWeight.Bold else FontWeight.Normal,
                    color = textColor,
                    modifier = Modifier.width(72.dp),
                    textAlign = when (index) {
                        0 -> TextAlign.Start
                        steps.size - 1 -> TextAlign.End
                        else -> TextAlign.Center
                    }
                )
            }
        }
    }
}

/**
 * UserJobBroadcastingScreen: Phase B.1 Screen for User when job is BROADCASTING.
 * Displays:
 * 1. Live animated Radar map scanning around user location.
 * 2. Floating Top Bar with back button and broadcast indicator.
 * 3. Bottom panel with countdown timer from platform settings, problem summary,
 *    live mini-bids list from nearby solvers, accept bid CTA, and cancel job option.
 */
@Composable
fun UserJobBroadcastingScreen(
    problem: ProblemEntity,
    viewModel: SomadhanViewModel,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val allBids by viewModel.allBids.collectAsStateWithLifecycle()
    val allProblems by viewModel.allProblems.collectAsStateWithLifecycle()
    val allPlatformSettings by viewModel.allPlatformSettings.collectAsStateWithLifecycle()
    val allUsers by viewModel.allUsers.collectAsStateWithLifecycle()
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()

    var showCancelDialog by remember { mutableStateOf(false) }
    var selectedBidId by remember { mutableStateOf<String?>(null) }
    var bidForGatewayPayment by remember { mutableStateOf<Pair<BidEntity, Double>?>(null) }
    var showPaymentConfirmationDialog by remember { mutableStateOf(false) }
    var pendingConfirmBid by remember { mutableStateOf<BidEntity?>(null) }
    var isAccepting by remember { mutableStateOf(false) }
    var actionError by remember { mutableStateOf<String?>(null) }

    // Phase I.3: Auto-redirect when job is cancelled in background (e.g. InstantJobExpiryWorker)
    LaunchedEffect(problem.jobStatus, problem.status) {
        if (problem.jobStatus == "CANCELLED" || problem.status == "CANCELLED") {
            Toast.makeText(context, "৫ মিনিটের মধ্যে কোনো বিড গ্রহণ না হওয়ায় পোস্টটি বাতিল হয়ে গেছে", Toast.LENGTH_LONG).show()
            onNavigateBack()
        }
    }

    // Read broadcast timeout setting (default 180s = 3 mins)
    val timeoutSeconds = remember(allPlatformSettings) {
        allPlatformSettings.find { it.key == "instant_job_broadcast_timeout_seconds" }?.value?.toLongOrNull() ?: 180L
    }

    // Read max active instant jobs per solver setting (default 1)
    val maxActivePerSolver = remember(allPlatformSettings) {
        allPlatformSettings.find { it.key == "instant_job_max_active_per_solver" }?.value?.toIntOrNull() ?: 1
    }

    // Dynamic ticking countdown
    val timerStart = problem.broadcastTimerStartedAt ?: problem.createdAt
    var remainingSeconds by remember(timerStart, timeoutSeconds) {
        val elapsed = (System.currentTimeMillis() - timerStart) / 1000
        mutableLongStateOf((timeoutSeconds - elapsed).coerceAtLeast(0L))
    }

    LaunchedEffect(timerStart, timeoutSeconds) {
        while (remainingSeconds > 0) {
            delay(1000)
            val elapsed = (System.currentTimeMillis() - timerStart) / 1000
            remainingSeconds = (timeoutSeconds - elapsed).coerceAtLeast(0L)
        }
    }

    val userLat = if (problem.latitude != 0.0) problem.latitude else 23.7557
    val userLng = if (problem.longitude != 0.0) problem.longitude else 90.3644

    // Live bids for this problem (Phase A.3 / Phase C)
    val problemBids = remember(allBids, problem.id) {
        allBids.filter { it.problemId == problem.id && it.status != "CANCELLED" }
    }

    // Sort bids by solver rating / reputation descending
    val sortedBids = remember(problemBids, allUsers) {
        problemBids.sortedByDescending { bid ->
            val solver = allUsers.find { it.id == bid.solverId }
            solver?.reputationScore?.takeIf { it > 0.0 } ?: bid.solverRating
        }
    }

    // Auto-select first available bid if nothing is selected
    LaunchedEffect(sortedBids) {
        if (selectedBidId == null && sortedBids.isNotEmpty()) {
            val firstAvailable = sortedBids.firstOrNull { bid ->
                val activeJobs = allProblems.count { prob ->
                    prob.isInstantJob &&
                    prob.acceptedSolverId == bid.solverId &&
                    prob.jobStatus in listOf("ON_WAY", "ON_THE_WAY", "ARRIVED", "IN_PROGRESS", "WORK_IN_PROGRESS", "ACCEPTED") &&
                    prob.status != "COMPLETED" && prob.status != "CANCELLED"
                }
                activeJobs < maxActivePerSolver
            }
            if (firstAvailable != null) {
                selectedBidId = firstAvailable.id
            }
        }
    }

    val selectedBid = remember(sortedBids, selectedBidId) {
        sortedBids.find { it.id == selectedBidId }
    }

    val isSelectedBidBusy = remember(selectedBid, allProblems, maxActivePerSolver) {
        if (selectedBid == null) false
        else {
            val activeJobs = allProblems.count { prob ->
                prob.isInstantJob &&
                prob.acceptedSolverId == selectedBid.solverId &&
                prob.jobStatus in listOf("ON_WAY", "ON_THE_WAY", "ARRIVED", "IN_PROGRESS", "WORK_IN_PROGRESS", "ACCEPTED") &&
                prob.status != "COMPLETED" && prob.status != "CANCELLED"
            }
            activeJobs >= maxActivePerSolver
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SomadhanBg)
            .testTag("user_job_broadcasting_screen")
    ) {
        // 1. RADAR SCAN MAP BACKGROUND
        RadarMapScanOverlay(
            userLat = userLat,
            userLng = userLng,
            modifier = Modifier.fillMaxSize()
        )

        // 2. TOP BAR
        val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = statusBarPadding + 10.dp, start = 14.dp, end = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                modifier = Modifier
                    .size(42.dp)
                    .shadow(elevation = 6.dp, shape = CircleShape)
                    .clickable { onNavigateBack() }
                    .testTag("broadcasting_back_button"),
                shape = CircleShape,
                color = Color.White
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "ফিরে যান",
                        tint = SomadhanTextPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Surface(
                modifier = Modifier
                    .weight(1f)
                    .shadow(elevation = 6.dp, shape = RoundedCornerShape(14.dp)),
                shape = RoundedCornerShape(14.dp),
                color = Color.White
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PulsingLiveDot()
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "জরুরি জব সম্প্রচার 📡",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.5.sp,
                            color = SomadhanTextPrimary
                        )
                        Text(
                            text = if (problemBids.isEmpty()) "আশেপাশের সলভারদের কাছে পৌঁছানো হচ্ছে..."
                            else "${DistanceUtil.toBengaliDigits(problemBids.size)}টি প্রস্তাব পাওয়া গেছে",
                            fontSize = 11.sp,
                            color = SomadhanTextSecondary
                        )
                    }
                }
            }
        }

        // 3. BOTTOM PANEL WITH COUNTDOWN, SUMMARY, AND BIDS
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .shadow(elevation = 16.dp, shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            color = Color.White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 14.dp)
            ) {
                // Drag handle
                Box(
                    modifier = Modifier
                        .size(width = 38.dp, height = 4.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(SomadhanBorder)
                        .align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Countdown Timer Header Card
                val progress = if (timeoutSeconds > 0) {
                    (remainingSeconds.toFloat() / timeoutSeconds.toFloat()).coerceIn(0f, 1f)
                } else 0f

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = SomadhanOrangeLight,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Timer,
                                    contentDescription = null,
                                    tint = SomadhanOrange,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (remainingSeconds > 0) "প্রস্তাব গ্রহণের সময় বাকি" else "সময় শেষ হয়েছে",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SomadhanOrangePressed
                                )
                            }

                            val minutes = remainingSeconds / 60
                            val secs = remainingSeconds % 60
                            Text(
                                text = "${DistanceUtil.toBengaliDigits(String.format("%02d:%02d", minutes, secs))} মি.",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 14.sp,
                                color = SomadhanOrangePressed
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = SomadhanOrange,
                            trackColor = Color.White.copy(alpha = 0.6f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Job Summary Header Card
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SomadhanCardBg,
                    border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanDivider),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = problem.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = SomadhanTextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (problem.userAddress.isNotBlank()) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = problem.userAddress,
                                    fontSize = 11.5.sp,
                                    color = SomadhanTextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "আপনার বাজেট",
                                fontSize = 10.5.sp,
                                color = SomadhanTextHint
                            )
                            val userBudgetText = if (problem.maxBudget > problem.minBudget) {
                                "৳ ${DistanceUtil.toBengaliDigits(problem.minBudget)} - ${DistanceUtil.toBengaliDigits(problem.maxBudget)}"
                            } else {
                                "৳ ${DistanceUtil.toBengaliDigits(problem.minBudget)}"
                            }
                            Text(
                                text = userBudgetText,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = SomadhanOrange
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // BIDS SECTION (PHASE C)
                if (sortedBids.isEmpty()) {
                    // Empty state with searching indicator
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 20.dp, horizontal = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            CircularProgressIndicator(
                                color = SomadhanOrange,
                                modifier = Modifier.size(28.dp),
                                strokeWidth = 3.dp
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "সলভারদের প্রস্তাবের অপেক্ষা করা হচ্ছে...",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.5.sp,
                                color = SomadhanTextPrimary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "আশেপাশের সলভাররা বিড দিলে সাথে সাথে এখানে দেখতে পাবেন।",
                                fontSize = 11.5.sp,
                                color = SomadhanTextSecondary,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Cancel Job Button
                    Button(
                        onClick = { showCancelDialog = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SomadhanErrorLight,
                            contentColor = SomadhanError
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(46.dp)
                            .testTag("cancel_broadcasting_job_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = null,
                            tint = SomadhanError,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "পোস্টটি বাতিল করুন",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.5.sp,
                            color = SomadhanError
                        )
                    }
                } else {
                    // Stage 0.5: Active Bids Selection Header
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = SomadhanOrangeLight,
                        modifier = Modifier.align(Alignment.Start)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(SomadhanOrange)
                            )
                            Text(
                                text = "${DistanceUtil.toBengaliDigits(sortedBids.size)}টি ইনস্ট্যান্ট বিড এসেছে",
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanOrangePressed
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "যেকোনো ১টি বিড বেছে নিন",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp,
                        color = SomadhanTextPrimary
                    )
                    Text(
                        text = "যেই সমাধানকারীকে বেছে নেবেন তিনিই কাজটি পাবেন",
                        fontSize = 12.sp,
                        color = SomadhanTextSecondary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Bids List
                    sortedBids.forEach { bid ->
                        val solver = allUsers.find { it.id == bid.solverId }
                        val activeJobs = allProblems.count { prob ->
                            prob.isInstantJob &&
                            prob.acceptedSolverId == bid.solverId &&
                            prob.jobStatus in listOf("ON_WAY", "ON_THE_WAY", "ARRIVED", "IN_PROGRESS", "WORK_IN_PROGRESS", "ACCEPTED") &&
                            prob.status != "COMPLETED" && prob.status != "CANCELLED"
                        }
                        val isSolverBusy = activeJobs >= maxActivePerSolver
                        val isSelected = selectedBidId == bid.id

                        val completedJobsCount = allProblems.count { it.acceptedSolverId == bid.solverId && it.status == "COMPLETED" }

                        BroadcastBidCard(
                            bid = bid,
                            solver = solver,
                            completedJobsCount = completedJobsCount,
                            isSelected = isSelected,
                            isBusy = isSolverBusy,
                            onSelect = {
                                if (!isSolverBusy) {
                                    selectedBidId = bid.id
                                    actionError = null
                                }
                            }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    actionError?.let { err ->
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = err,
                            fontSize = 12.sp,
                            color = SomadhanError,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Action Buttons (বাতিল & কনফার্ম করুন)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Cancel Button (Phase I.4: Direct cancel dialog)
                        Button(
                            onClick = {
                                showCancelDialog = true
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SomadhanBg,
                                contentColor = SomadhanTextSecondary
                            ),
                            border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanBorder),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp)
                                .testTag("cancel_bid_selection_button")
                        ) {
                            Text(
                                text = "বাতিল",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.5.sp,
                                color = SomadhanTextSecondary
                            )
                        }

                        // Confirm Button (Phase I.2)
                        Button(
                            onClick = {
                                val currentBid = selectedBid
                                if (currentBid == null) {
                                    actionError = "অনুগ্রহ করে একটি বিড নির্বাচন করুন"
                                    return@Button
                                }
                                if (isSelectedBidBusy) {
                                    actionError = "এই সমাধানকারী বর্তমানে অন্য কাজে ব্যস্ত আছেন।"
                                    return@Button
                                }

                                actionError = null
                                val userBalance = currentUser?.balance ?: 0.0
                                val bidAmount = currentBid.amount

                                if (userBalance <= 0.0) {
                                    // কেস গ — আগের মতোই, সরাসরি গেটওয়ে
                                    bidForGatewayPayment = Pair(currentBid, bidAmount)
                                } else {
                                    // কেস ক/খ — নতুন popup দেখাও
                                    pendingConfirmBid = currentBid
                                    showPaymentConfirmationDialog = true
                                }
                            },
                            enabled = selectedBid != null && !isSelectedBidBusy && !isAccepting,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SomadhanOrange,
                                disabledContainerColor = SomadhanOrange.copy(alpha = 0.5f)
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1.6f)
                                .height(46.dp)
                                .testTag("confirm_bid_selection_button")
                        ) {
                            if (isAccepting) {
                                CircularProgressIndicator(
                                    color = Color.White,
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "কনফার্ম হচ্ছে...",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = Color.White
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(17.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "কনফার্ম করুন",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.5.sp,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Phase I.1 & I.2: Payment Confirmation Dialog
    if (showPaymentConfirmationDialog && pendingConfirmBid != null) {
        val targetBid = pendingConfirmBid!!
        val userBalance = currentUser?.balance ?: 0.0
        val bidAmount = targetBid.amount
        PaymentConfirmationDialog(
            walletBalance = userBalance,
            bidAmount = bidAmount,
            onProceed = {
                showPaymentConfirmationDialog = false
                if (userBalance >= bidAmount) {
                    isAccepting = true
                    viewModel.acceptInstantJobBid(
                        problem = problem,
                        bid = targetBid,
                        userLiveLat = userLat,
                        userLiveLng = userLng,
                        onSuccess = {
                            isAccepting = false
                            Toast.makeText(context, "বিড সফলভাবে গৃহীত হয়েছে! 🚀", Toast.LENGTH_SHORT).show()
                        }
                    )
                } else {
                    bidForGatewayPayment = Pair(targetBid, bidAmount - userBalance)
                }
            },
            onDismiss = {
                showPaymentConfirmationDialog = false
                pendingConfirmBid = null
            }
        )
    }

    // Escrow Merchant Payment Dialog for Bid Selection
    if (bidForGatewayPayment != null) {
        val (targetBid, payableAmount) = bidForGatewayPayment!!
        MerchantPaymentDialog(
            amount = payableAmount,
            problemTitle = problem.title,
            solverName = targetBid.solverName ?: "দক্ষ সমাধানকারী",
            onPaymentSuccess = {
                val b = targetBid
                bidForGatewayPayment = null
                isAccepting = true
                viewModel.acceptInstantJobBid(
                    problem = problem,
                    bid = b,
                    userLiveLat = userLat,
                    userLiveLng = userLng,
                    onSuccess = {
                        isAccepting = false
                        Toast.makeText(context, "পেমেন্ট সম্পন্ন ও বিড গৃহীত হয়েছে! 🚀", Toast.LENGTH_SHORT).show()
                    }
                )
            },
            onDismissRequest = {
                bidForGatewayPayment = null
            }
        )
    }

    // Cancel Job Confirmation Dialog
    if (showCancelDialog) {
        AlertDialog(
            onDismissRequest = { showCancelDialog = false },
            title = {
                Text(
                    text = "পোস্ট বাতিল করতে চান?",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            },
            text = {
                Text(
                    text = "আপনি কি নিশ্চিত যে সম্প্রচারটি বন্ধ করে পোস্টটি বাতিল করতে চান?",
                    fontSize = 13.5.sp,
                    color = SomadhanTextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showCancelDialog = false
                        viewModel.cancelInstantJob(problem.id) {
                            onNavigateBack()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanError)
                ) {
                    Text("হ্যাঁ, বাতিল করুন", color = Color.White, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showCancelDialog = false }) {
                    Text("না", color = SomadhanTextSecondary)
                }
            }
        )
    }
}

/**
 * BroadcastBidCard: Selectable card displaying an individual solver's bid in the broadcasting sheet.
 */
@Composable
fun BroadcastBidCard(
    bid: BidEntity,
    solver: UserEntity?,
    completedJobsCount: Int,
    isSelected: Boolean,
    isBusy: Boolean,
    onSelect: () -> Unit
) {
    val solverName = solver?.name ?: bid.solverName ?: "দক্ষ সমাধানকারী"
    val ratingScore = solver?.reputationScore?.takeIf { it > 0.0 } ?: bid.solverRating.takeIf { it > 0.0 } ?: 4.9
    val initialChar = solverName.trim().take(1).ifBlank { "স" }

    val elapsedMs = (System.currentTimeMillis() - bid.createdAt).coerceAtLeast(0L)
    val elapsedMins = (elapsedMs / (60 * 1000)).toInt()
    val relativeTimeText = when {
        elapsedMins <= 0 -> "এখন"
        elapsedMins < 60 -> "${DistanceUtil.toBengaliDigits(elapsedMins)} মিনিট আগে"
        else -> "${DistanceUtil.toBengaliDigits(elapsedMins / 60)} ঘণ্টা আগে"
    }

    val cardBg = if (isSelected) SomadhanOrangeLight.copy(alpha = 0.35f) else SomadhanCardBg
    val cardBorder = if (isSelected) androidx.compose.foundation.BorderStroke(1.5.dp, SomadhanOrange)
    else androidx.compose.foundation.BorderStroke(1.dp, SomadhanDivider)

    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = cardBorder,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = !isBusy) { onSelect() }
            .testTag("bid_card_${bid.id}")
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .alpha(if (isBusy) 0.55f else 1f)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Radio/Checkmark + Solver info
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    // Selection indicator
                    if (isBusy) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "ব্যস্ত",
                            tint = SomadhanTextHint,
                            modifier = Modifier.size(18.dp)
                        )
                    } else if (isSelected) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "নির্বাচিত",
                            tint = SomadhanOrange,
                            modifier = Modifier.size(20.dp)
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.RadioButtonUnchecked,
                            contentDescription = "নির্বাচন করুন",
                            tint = SomadhanBorder,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    // Avatar
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(if (isSelected) SomadhanOrange.copy(alpha = 0.15f) else SomadhanOrangeLight),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = initialChar,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = SomadhanOrangePressed
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = solverName,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.5.sp,
                                color = if (isBusy) SomadhanTextSecondary else SomadhanTextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "•",
                                color = SomadhanTextHint,
                                fontSize = 12.sp
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = SomadhanOrange,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(
                                text = String.format("%.1f", ratingScore),
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanTextPrimary
                            )
                        }

                        Spacer(modifier = Modifier.height(2.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "${DistanceUtil.toBengaliDigits(completedJobsCount)}+ কাজ সম্পন্ন • $relativeTimeText",
                                fontSize = 11.sp,
                                color = SomadhanTextSecondary
                            )
                        }

                        if (bid.estimatedTime.isNotBlank()) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "পৌঁছাতে: ${bid.estimatedTime}",
                                fontSize = 11.sp,
                                color = SomadhanSuccess,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        if (isBusy) {
                            Spacer(modifier = Modifier.height(3.dp))
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = SomadhanErrorLight
                            ) {
                                Text(
                                    text = "এই মুহূর্তে ব্যস্ত",
                                    color = SomadhanError,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }

                // Bid price
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "৳ ${DistanceUtil.toBengaliDigits(bid.amount.toInt())}",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.5.sp,
                        color = if (isBusy) SomadhanTextSecondary else SomadhanOrange
                    )
                }
            }

            if (bid.message.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = bid.message,
                    fontSize = 11.5.sp,
                    color = SomadhanTextSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

/**
 * RadarMapScanOverlay: Animated radar map canvas with animated concentric ripples.
 */
@Composable
fun RadarMapScanOverlay(
    userLat: Double,
    userLng: Double,
    modifier: Modifier = Modifier
) {
    val userLatLng = remember(userLat, userLng) { LatLng(userLat, userLng) }
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(userLatLng, 15f)
    }

    val infiniteTransition = rememberInfiniteTransition(label = "radar_waves")
    val wave1 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wave1"
    )
    val wave2 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, delayMillis = 800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wave2"
    )
    val wave3 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, delayMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wave3"
    )

    val isMapsApiKeyConfigured = remember {
        val key = com.example.BuildConfig.MAPS_API_KEY
        key.isNotBlank() &&
            !key.equals("YOUR_MAPS_API_KEY", ignoreCase = true) &&
            !key.startsWith("YOUR_", ignoreCase = true) &&
            !key.startsWith("AIzaSyDummy", ignoreCase = true)
    }

    Box(modifier = modifier) {
        // Fallback canvas grid
        JobTrackingCanvasFallback(
            status = "BROADCASTING",
            modifier = Modifier.fillMaxSize()
        )

        // Google Map Composable Layer (Rendered only when valid Maps API key is configured)
        if (isMapsApiKeyConfigured) {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                properties = MapProperties(isMyLocationEnabled = false),
                uiSettings = MapUiSettings(
                    zoomControlsEnabled = false,
                    compassEnabled = false,
                    mapToolbarEnabled = false
                )
            ) {
                Marker(
                    state = MarkerState(position = userLatLng),
                    title = "আপনার অবস্থান",
                    snippet = "জরুরি জব সম্প্রচার কেন্দ্র"
                )
            }
        }

        // Radar Ripple Wave Overlay
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width * 0.5f
            val cy = size.height * 0.38f
            val maxRadius = size.width * 0.6f

            listOf(wave1, wave2, wave3).forEach { progress ->
                val radius = maxRadius * progress
                val alpha = (1f - progress).coerceIn(0f, 1f) * 0.45f
                drawCircle(
                    color = SomadhanOrange.copy(alpha = alpha),
                    radius = radius,
                    center = Offset(cx, cy)
                )
                drawCircle(
                    color = SomadhanOrange.copy(alpha = alpha * 0.8f),
                    radius = radius,
                    center = Offset(cx, cy),
                    style = Stroke(width = 3f)
                )
            }
        }
    }
}

/**
 * JobCompletionSummaryScreen (Phase L)
 *
 * Full-screen completion summary shown when an instant job is completed.
 * Features:
 * - Stepper with all 4 stages completed (✓)
 * - Dynamic Timeline from existing timestamps (createdAt, acceptedAt2, onWayAt, arrivedAt, jobStartedAt, completedAt)
 * - Other party's profile card (photo/avatar, name, role badge, category/rating)
 * - Final payment calculation (Base bid + Confirmed Extra - Commission for Solver only)
 * - Single "ফিরে যান" button that calls onNavigateBack()
 */
@Composable
fun JobCompletionSummaryScreen(
    problem: ProblemEntity,
    otherUser: UserEntity?,
    isUserRole: Boolean,
    allPlatformSettings: List<PlatformSettingEntity>,
    viewModel: SomadhanViewModel? = null,
    onNavigateBack: () -> Unit
) {
    val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    // Pricing calculation
    val baseAmount = problem.acceptedAmount ?: problem.minBudget ?: 0.0
    val extraAmount = problem.confirmedExtraAmountTotal
    val totalGross = baseAmount + extraAmount

    // Solver-only commission calculation with centralized breakdown (Phase N.3)
    var commissionBreakdown by remember(problem.id, baseAmount, extraAmount, problem.appliedCommissionRate) {
        mutableStateOf<SomadhanRepository.CommissionBreakdown?>(null)
    }

    LaunchedEffect(problem.id, baseAmount, extraAmount, problem.appliedCommissionRate) {
        val sId = problem.acceptedSolverId ?: ""
        if (viewModel != null) {
            commissionBreakdown = viewModel.previewCommissionBreakdown(problem, sId, baseAmount, extraAmount)
        }
    }

    val defaultCommissionRate = allPlatformSettings.find { it.key == "commission_percent" }?.value?.toDoubleOrNull() ?: 10.0
    val solverCommissionRate = problem.appliedCommissionRate ?: defaultCommissionRate
    val fallbackPlatformFee = (totalGross * solverCommissionRate) / 100.0
    val fallbackNetSolverAmount = (totalGross - fallbackPlatformFee).coerceAtLeast(0.0)

    val finalBaseCommission = commissionBreakdown?.baseCommission ?: ((baseAmount * solverCommissionRate) / 100.0)
    val finalExtraCommission = commissionBreakdown?.extraCommission ?: ((extraAmount * solverCommissionRate) / 100.0)
    val finalTotalCommission = commissionBreakdown?.totalCommission ?: fallbackPlatformFee
    val netSolverEarnings = commissionBreakdown?.netAmount ?: fallbackNetSolverAmount
    val wasFreeQuota = commissionBreakdown?.wasFreeQuotaJob ?: (solverCommissionRate == 0.0)

    fun formatTimelineBengali(ts: Long?): String {
        if (ts == null || ts <= 0L) return "—"
        val sdf = SimpleDateFormat("dd MMM, hh:mm a", Locale.ENGLISH)
        val formatted = sdf.format(Date(ts))
        val englishMonths = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
        val banglaMonths = listOf("জানু", "ফেব্রু", "মার্চ", "এপ্রিল", "মে", "জুন", "জুলাই", "আগস্ট", "সেপ্টে", "অক্টো", "নভে", "ডিসে")
        var result = formatted
        for (i in englishMonths.indices) {
            result = result.replace(englishMonths[i], banglaMonths[i])
        }
        return DistanceUtil.toBengaliDigits(result)
    }

    Scaffold(
        containerColor = SomadhanBg,
        topBar = {
            Surface(
                color = SomadhanCardBg,
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = statusBarPadding + 6.dp, bottom = 12.dp, start = 12.dp, end = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.testTag("completion_summary_top_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "ফিরে যান",
                            tint = SomadhanTextPrimary
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "কাজ সম্পন্ন হওয়ার সামারি",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = SomadhanTextPrimary
                    )
                }
            }
        },
        bottomBar = {
            Surface(
                color = SomadhanCardBg,
                shadowElevation = 8.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Button(
                        onClick = onNavigateBack,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("completion_summary_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "ফিরে যান",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Success Hero Banner
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = SomadhanSuccessLight.copy(alpha = 0.45f)),
                border = BorderStroke(1.dp, SomadhanSuccess.copy(alpha = 0.3f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("completion_success_banner")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(SomadhanSuccess),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "কাজটি সফলভাবে সম্পন্ন হয়েছে! 🎉",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = SomadhanSuccess
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = problem.title.ifBlank { "জরুরি সমস্যা সমাধান" },
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = SomadhanTextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "ক্যাটাগরি: ${problem.categoryName.ifBlank { "সাধারণ" }}",
                            fontSize = 11.5.sp,
                            color = SomadhanTextSecondary
                        )
                    }
                }
            }

            // 2. Stepper — All 4 Steps Done (✓)
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
                border = BorderStroke(1.dp, SomadhanBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "কাজের অগ্রগতি ধাপসমূহ",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = SomadhanTextPrimary
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    TrackingProgressStepper(currentStepIdx = 5) // Step 5 means all 1..4 are complete
                }
            }

            // 3. Dynamic Timeline Card
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
                border = BorderStroke(1.dp, SomadhanBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("completion_timeline_card")
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Timer,
                            contentDescription = null,
                            tint = SomadhanOrange,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "কাজের টাইমলাইন বিবরণ",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = SomadhanTextPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    val timelineItems = listOf(
                        Triple("পোস্ট হয়েছে", problem.createdAt, Icons.Default.Add),
                        Triple("বিড গৃহীত", problem.acceptedAt2 ?: problem.createdAt, Icons.Default.Check),
                        Triple("রওনা দিয়েছেন", problem.onWayAt ?: problem.acceptedAt2 ?: problem.createdAt, Icons.Default.LocationOn),
                        Triple("পৌঁছেছেন", problem.arrivedAt ?: problem.onWayAt ?: problem.createdAt, Icons.Default.Flag),
                        Triple("কাজ শুরু", problem.jobStartedAt ?: problem.arrivedAt ?: problem.createdAt, Icons.Default.Bolt),
                        Triple("কাজ সম্পন্ন হয়েছে", problem.completedAt ?: System.currentTimeMillis(), Icons.Default.CheckCircle)
                    )

                    timelineItems.forEachIndexed { index, (label, timestamp, icon) ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .clip(CircleShape)
                                        .background(SomadhanSuccessLight),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = null,
                                        tint = SomadhanSuccess,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                if (index < timelineItems.size - 1) {
                                    Box(
                                        modifier = Modifier
                                            .width(2.dp)
                                            .height(20.dp)
                                            .background(SomadhanSuccess.copy(alpha = 0.5f))
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = if (index < timelineItems.size - 1) 12.dp else 0.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = label,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = SomadhanTextPrimary
                                )
                                Text(
                                    text = formatTimelineBengali(timestamp),
                                    fontSize = 12.sp,
                                    color = SomadhanTextSecondary
                                )
                            }
                        }
                    }
                }
            }

            // 4. Other Party's Profile Card
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
                border = BorderStroke(1.dp, SomadhanBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("completion_profile_card")
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (isUserRole) "সমাধানকারীর তথ্য" else "সেবাগ্রহীতার তথ্য",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = SomadhanTextPrimary
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    val name = if (isUserRole) {
                        problem.acceptedSolverName ?: otherUser?.name ?: "দক্ষ সমাধানকারী"
                    } else {
                        problem.userName.ifBlank { otherUser?.name ?: "সম্মানিত সেবাগ্রহীতা" }
                    }

                    val roleBadge = if (isUserRole) "দক্ষ সমাধানকারী" else "সেবাগ্রহীতা"
                    val rating = otherUser?.reputationScore?.let { String.format("%.1f", it) } ?: "৫.০"

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(if (isUserRole) SomadhanOrangeLight else SomadhanInfoLight),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = name.take(1).uppercase(),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isUserRole) SomadhanOrangePressed else SomadhanInfo
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = name,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SomadhanTextPrimary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = SomadhanOrangeLight
                                ) {
                                    Text(
                                        text = roleBadge,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = SomadhanOrangePressed,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(3.dp))

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                if (isUserRole) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = null,
                                        tint = SomadhanOrange,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = "${DistanceUtil.toBengaliDigits(rating)} রেটিং",
                                        fontSize = 12.sp,
                                        color = SomadhanTextSecondary
                                    )
                                } else {
                                    Text(
                                        text = problem.userAddress.ifBlank { "বসিলা মেইন রোড, ঢাকা" },
                                        fontSize = 12.sp,
                                        color = SomadhanTextSecondary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 5. Final Payment Breakdown Card
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
                border = BorderStroke(1.dp, SomadhanBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("completion_payment_card")
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AccountBalanceWallet,
                            contentDescription = null,
                            tint = SomadhanOrange,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "চূড়ান্ত হিসাব ও পেমেন্ট বিবরণী",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = SomadhanTextPrimary
                        )
                    }

                    HorizontalDivider(color = SomadhanDivider, thickness = 0.8.dp)

                    // Base Bid
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "মূল বিড অ্যামাউন্ট:", fontSize = 13.sp, color = SomadhanTextSecondary)
                        Text(
                            text = "৳ ${DistanceUtil.toBengaliDigits(baseAmount)}",
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = SomadhanTextPrimary
                        )
                    }

                    // Extra Amount (if any)
                    if (extraAmount > 0.0) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "অতিরিক্ত বিল (অনুমোদিত):", fontSize = 13.sp, color = SomadhanTextSecondary)
                            Text(
                                text = "+ ৳ ${DistanceUtil.toBengaliDigits(extraAmount)}",
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = SomadhanOrangePressed
                            )
                        }
                    }

                    // Total Gross
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "মোট বিল:",
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = SomadhanTextPrimary
                        )
                        Text(
                            text = "৳ ${DistanceUtil.toBengaliDigits(totalGross)}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = SomadhanTextPrimary
                        )
                    }

                    // Solver View: Commission & Net Payout (Phase M & N)
                    if (!isUserRole) {
                        HorizontalDivider(color = SomadhanDivider, thickness = 0.8.dp)

                        if (extraAmount > 0.0) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = if (wasFreeQuota) "মূল বিডের কমিশন (ফ্রি কোটা):" else "মূল বিডের কমিশন (${DistanceUtil.toBengaliDigits(solverCommissionRate)}%):",
                                        fontSize = 13.sp,
                                        color = SomadhanTextSecondary
                                    )
                                    Text(
                                        text = if (wasFreeQuota) "৳ ০ (ফ্রি)" else "- ৳ ${DistanceUtil.toBengaliDigits(finalBaseCommission.toInt())}",
                                        fontSize = 13.5.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (wasFreeQuota) SomadhanSuccess else SomadhanError
                                    )
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "অতিরিক্ত বিলের কমিশন (ছাড়সহ):",
                                        fontSize = 13.sp,
                                        color = SomadhanTextSecondary
                                    )
                                    Text(
                                        text = "- ৳ ${DistanceUtil.toBengaliDigits(finalExtraCommission.toInt())}",
                                        fontSize = 13.5.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = SomadhanError
                                    )
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "মোট প্ল্যাটফর্ম ফি:",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = SomadhanTextSecondary
                                    )
                                    Text(
                                        text = "- ৳ ${DistanceUtil.toBengaliDigits(finalTotalCommission.toInt())}",
                                        fontSize = 13.5.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = SomadhanError
                                    )
                                }
                            }
                        } else {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = if (wasFreeQuota) "প্ল্যাটফর্ম ফি (ফ্রি কোটা ০%):" else "প্ল্যাটফর্ম ফি (${DistanceUtil.toBengaliDigits(solverCommissionRate)}%):",
                                    fontSize = 13.sp,
                                    color = SomadhanTextSecondary
                                )
                                Text(
                                    text = if (wasFreeQuota) "৳ ০ (ফ্রি)" else "- ৳ ${DistanceUtil.toBengaliDigits(finalTotalCommission.toInt())}",
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (wasFreeQuota) SomadhanSuccess else SomadhanError
                                )
                            }
                        }

                        HorizontalDivider(color = SomadhanDivider, thickness = 0.8.dp)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "ওয়ালেটে মোট জমা (নিট আয়):",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanSuccess
                            )
                            Text(
                                text = "৳ ${DistanceUtil.toBengaliDigits(netSolverEarnings.toInt())}",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanSuccess
                            )
                        }
                    } else {
                        // User View: Only Escrow Released Total (NO COMMISSION SHOWN)
                        HorizontalDivider(color = SomadhanDivider, thickness = 0.8.dp)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "মোট পরিশোধিত অর্থ (এসক্রো থেকে নিষ্পন্ন):",
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanSuccess
                            )
                            Text(
                                text = "৳ ${DistanceUtil.toBengaliDigits(totalGross)}",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanSuccess
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}
