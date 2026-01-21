package com.jesuscastaner.actividad2

import com.google.gson.annotations.SerializedName

/**
 * Data class que representa un piloto de Formula 1.
 */
data class Driver(
    @SerializedName("meeting_key") val meetingKey: Int,
    @SerializedName("session_key") val sessionKey: Int,
    @SerializedName("driver_number") val driverNumber: Int,
    @SerializedName("broadcast_name") val broadcastName: String,
    @SerializedName("full_name") val fullName: String,
    @SerializedName("name_acronym") val nameAcronym: String,
    @SerializedName("team_name") val teamName: String,
    @SerializedName("team_colour") val teamColour: String,
    @SerializedName("first_name") val firstName: String,
    @SerializedName("last_name") val lastName: String,
    @SerializedName("headshot_url") val headshotUrl: String,
    @SerializedName("country_code") val countryCode: String
)

/*
No se ha creado un 'DriverResponse' porque la API devuelve directamente una
coleccion de objetos JSON con una estructura de tipo 'Driver'; es decir:

[
  {
    "meeting_key": 1140,
    "session_key": 7763,
    "driver_number": 1,
    "broadcast_name": "M VERSTAPPEN",
    "full_name": "Max VERSTAPPEN",
    "name_acronym": "VER",
    "team_name": "Red Bull Racing",
    "team_colour": "3671C6",
    "first_name": "Max",
    "last_name": "Verstappen",
    "headshot_url": "https://www.formula1.com/content/dam/fom-website/drivers/M/MAXVER01_Max_Verstappen/maxver01.png.transform/1col/image.png",
    "country_code": "NED"
  },
  {
    "meeting_key": 1140,
    "session_key": 7763,
    "driver_number": 2,
    "broadcast_name": "L SARGEANT",
    "full_name": "Logan SARGEANT",
    "name_acronym": "SAR",
    "team_name": "Williams",
    "team_colour": "37BEDD",
    "first_name": "Logan",
    "last_name": "Sargeant",
    "headshot_url": "https://www.formula1.com/content/dam/fom-website/drivers/L/LOGSAR01_Logan_Sargeant/logsar01.png.transform/1col/image.png",
    "country_code": "USA"
  },
  ... etc.
 */