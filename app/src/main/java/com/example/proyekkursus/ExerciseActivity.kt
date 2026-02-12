package com.example.proyekkursus

import android.graphics.PointF
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ExerciseActivity : AppCompatActivity() {

    private lateinit var matchingView: MatchingView
    private lateinit var btnSubmit: Button
    private lateinit var btnReset: Button
    private lateinit var container: LinearLayout

    private val imageLabels = listOf("Tulang Rusuk", "Tulang Ekor", "Tulang Kering", "Tulang Paha")

    private val matchedPairs = mutableListOf<Pair<Int, Int>>()
    private val leftPoints = mutableMapOf<Int, PointF>()
    private val rightPoints = mutableMapOf<Int, PointF>()
    private val correctPairs = mutableMapOf<Int, String>()
    private var selectedLeft: Int? = null

    private val leftRadioButtons = mutableListOf<RadioButton>()
    private val rightRadioButtons = mutableListOf<RadioButton>()
    private val rightLabelMap = mutableMapOf<Int, String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.exercise)

        matchingView = findViewById(R.id.matchingView)
        btnSubmit = findViewById(R.id.btnSubmit)
        btnReset = findViewById(R.id.btnReset)
        container = findViewById(R.id.matchingItemsContainer)

        val shuffledLabels = imageLabels.shuffled()

        imageLabels.forEachIndexed { index, label ->
            val itemLayout = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { bottomMargin = 40 }
                gravity = LinearLayout.VERTICAL
            }

            // Gambar
            val image = ImageView(this).apply {
                setImageResource(getImageResId(index))
                layoutParams = LinearLayout.LayoutParams(250, 250)
                scaleType = ImageView.ScaleType.CENTER_CROP
            }

            // Radio kiri (untuk gambar)
            val leftRadio = RadioButton(this).apply { id = View.generateViewId() }
            leftRadioButtons.add(leftRadio)
            correctPairs[leftRadio.id] = label

            leftRadio.setOnClickListener {
                selectedLeft = leftRadio.id
                leftPoints[leftRadio.id] = getRelativePosition(leftRadio, matchingView)
            }

            // Spacer
            val spacer = Space(this).apply {
                layoutParams = LinearLayout.LayoutParams(40, 1)
            }

            // Radio kanan (untuk teks)
            val rightRadio = RadioButton(this).apply { id = View.generateViewId() }
            rightRadioButtons.add(rightRadio)
            rightLabelMap[rightRadio.id] = shuffledLabels[index]

            rightRadio.setOnClickListener {
                val rightId = rightRadio.id
                rightPoints[rightRadio.id] = getRelativePosition(rightRadio, matchingView)

                selectedLeft?.let { leftId ->
                    if (leftPoints.containsKey(leftId) && rightPoints.containsKey(rightId)) {
                        matchingView.addLine(leftPoints[leftId]!!, rightPoints[rightId]!!)
                        matchedPairs.add(Pair(leftId, rightId))
                        selectedLeft = null
                    }
                }
            }

            // Label teks kanan
            val labelText = TextView(this).apply {
                text = shuffledLabels[index]
                textSize = 16f
                setPadding(12, 0, 0, 0)
            }

            // Tambah ke layout
            itemLayout.addView(image)
            itemLayout.addView(leftRadio)
            itemLayout.addView(spacer)
            itemLayout.addView(rightRadio)
            itemLayout.addView(labelText)

            container.addView(itemLayout)
        }

        btnSubmit.setOnClickListener {
            var correct = 0
            for ((leftId, rightId) in matchedPairs) {
                val expected = correctPairs[leftId]
                val actual = rightLabelMap[rightId]
                if (expected == actual) correct++
            }

            Toast.makeText(
                this,
                "Jawaban Benar: $correct dari ${matchedPairs.size} pasang",
                Toast.LENGTH_LONG
            ).show()
        }

        btnReset.setOnClickListener {
            matchedPairs.clear()
            matchingView.clearLines()
            selectedLeft = null
            leftRadioButtons.forEach { it.isChecked = false }
            rightRadioButtons.forEach { it.isChecked = false }
        }

        val backButton = findViewById<ImageView>(R.id.iconLeft)
        backButton.setOnClickListener {
            finish()
        }

    }

    private fun getRelativePosition(view: View, relativeTo: View): PointF {
        val locView = IntArray(2)
        val locRelative = IntArray(2)
        view.getLocationOnScreen(locView)
        relativeTo.getLocationOnScreen(locRelative)

        val x = (locView[0] - locRelative[0]) + view.width / 2f
        val y = (locView[1] - locRelative[1]) + view.height / 2f
        return PointF(x, y)
    }

    private fun getImageResId(index: Int): Int {
        return when (index) {
            0 -> R.drawable.gambarasli1
            1 -> R.drawable.gambarasli2
            2 -> R.drawable.gambarasli3
            3 -> R.drawable.gambarasli4
            else -> R.drawable.ic_launcher_foreground
        }
    }
}
