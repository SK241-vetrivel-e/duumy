package com.example.facerecognitionapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.viewpager2.widget.ViewPager2
import java.io.File

class GalleryActivity : ComponentActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_gallery
        )

        val viewPager =
            findViewById<ViewPager2>(
                R.id.viewPager
            )

        val galleryItems =
            mutableListOf<GalleryItem>()

        val folder = File(
            filesDir,
            "CapturedFaces"
        )

        if (folder.exists()) {

            folder.listFiles()
                ?.sortedByDescending {
                    it.lastModified()
                }
                ?.forEach { file ->

                    val personName =
                        file.nameWithoutExtension
                            .substringBefore("_")

                    galleryItems.add(
                        GalleryItem(
                            file.absolutePath,
                            personName
                        )
                    )
                }
        }

        viewPager.adapter =
            GalleryPagerAdapter(
                galleryItems
            ) {

                if (galleryItems.isEmpty()) {

                    finish()
                }
            }
    }
}