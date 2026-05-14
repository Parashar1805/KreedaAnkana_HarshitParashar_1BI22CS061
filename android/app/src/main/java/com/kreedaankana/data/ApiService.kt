package com.kreedaankana.data

import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @POST("api/users/profile")
    suspend fun updateProfile(@Body profile: ProfileRequest): Response<MessageResponse>

    @GET("api/teams")
    suspend fun getTeams(): Response<List<Team>>

    @POST("api/teams")
    suspend fun createTeam(@Body team: TeamRequest): Response<IdResponse>

    @GET("api/bookings")
    suspend fun getBookings(@Query("date") date: String): Response<List<Booking>>

    @POST("api/bookings")
    suspend fun bookSlot(@Body booking: BookingRequest): Response<IdResponse>

    @GET("api/challenges")
    suspend fun getChallenges(): Response<List<Challenge>>

    @POST("api/challenges")
    suspend fun postChallenge(@Body challenge: ChallengeRequest): Response<IdResponse>

    @POST("api/challenges/{id}/accept")
    suspend fun acceptChallenge(@Path("id") id: String, @Body request: AcceptRequest): Response<MessageResponse>

    @GET("api/matches")
    suspend fun getMatches(): Response<List<Match>>

    @POST("api/matches/{id}/score")
    suspend fun updateScore(@Path("id") id: String, @Body score: ScoreRequest): Response<MessageResponse>
}

data class ProfileRequest(val name: String, val role: String)
data class TeamRequest(val name: String, val sportType: String)
data class BookingRequest(val teamId: String, val teamName: String, val date: String, val timeSlot: String)
data class ChallengeRequest(val sport: String, val date: String, val timeSlot: String, val message: String, val creatorTeamId: String, val creatorTeamName: String)
data class AcceptRequest(val teamId: String, val teamName: String)
data class ScoreRequest(val score1: Int, val score2: Int, val winnerId: String)

data class Team(val id: String, val name: String, val sportType: String, val adminId: String)
data class Booking(val id: String, val teamId: String, val teamName: String, val date: String, val timeSlot: String, val status: String)
data class Challenge(
    val id: String, 
    val creatorTeamId: String, 
    val creatorTeamName: String, 
    val creatorUserId: String,
    val sport: String, 
    val date: String, 
    val timeSlot: String,
    val message: String,
    val status: String,
    val acceptedByTeamId: String? = null,
    val acceptedByTeamName: String? = null,
    val acceptedByUserId: String? = null
)
data class Match(val id: String, val team1Name: String, val team2Name: String, val date: String, val score1: Int?, val score2: Int?, val status: String)

data class IdResponse(val id: String, val message: String)
data class MessageResponse(val message: String)
