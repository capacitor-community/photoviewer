package com.getcapacitor.community.media.photoviewer.adapter

import android.os.Parcel
import android.os.Parcelable

data class Image(
        val url: String?,
        val title: String? = null
): Parcelable {
    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(url)
        parcel.writeString(title)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Image> {
        override fun createFromParcel(parcel: Parcel): Image {
            return Image(parcel.readString(), parcel.readString())
        }

        override fun newArray(size: Int): Array<Image?> = arrayOfNulls(size)
    }
}
