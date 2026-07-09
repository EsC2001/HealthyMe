package com.example.healthyme.repository

class FirebaseRepository {

    private val database = FirebaseManager.databaseReference

    /**
     * Creates or updates a user profile.
     */
    fun saveUser(
        user: User,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {

        database.child("users")
            .child(user.uid)
            .child("profile")
            .setValue(user)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(it)
            }

    }

    /**
     * Retrieves a user's profile.
     */
    fun getUser(
        uid: String,
        callback: (User?) -> Unit
    ) {

        database.child("users")
            .child(uid)
            .child("profile")
            .addListenerForSingleValueEvent(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    callback(snapshot.getValue(User::class.java))

                }

                override fun onCancelled(error: DatabaseError) {

                    callback(null)

                }

            })

    }

    /**
     * Saves today's hydration.
     */
    fun saveHydration(
        uid: String,
        hydration: Hydration,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {

        database.child("users")
            .child(uid)
            .child("hydration")
            .child(hydration.date)
            .setValue(hydration)
            .addOnSuccessListener {

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it)

            }

    }

    /**
     * Reads hydration by date.
     */
    fun getHydration(
        uid: String,
        date: String,
        callback: (Hydration?) -> Unit
    ) {

        database.child("users")
            .child(uid)
            .child("hydration")
            .child(date)
            .addListenerForSingleValueEvent(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    callback(snapshot.getValue(Hydration::class.java))

                }

                override fun onCancelled(error: DatabaseError) {

                    callback(null)

                }

            })

    }

    /**
     * Saves sleep.
     */
    fun saveSleep(
        uid: String,
        sleep: Sleep,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {

        database.child("users")
            .child(uid)
            .child("sleep")
            .child(sleep.date)
            .setValue(sleep)
            .addOnSuccessListener {

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it)

            }

    }

    /**
     * Reads sleep.
     */
    fun getSleep(
        uid: String,
        date: String,
        callback: (Sleep?) -> Unit
    ) {

        database.child("users")
            .child(uid)
            .child("sleep")
            .child(date)
            .addListenerForSingleValueEvent(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    callback(snapshot.getValue(Sleep::class.java))

                }

                override fun onCancelled(error: DatabaseError) {

                    callback(null)

                }

            })

    }

    /**
     * Saves steps.
     */
    fun saveSteps(
        uid: String,
        steps: Steps,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {

        database.child("users")
            .child(uid)
            .child("steps")
            .child(steps.date)
            .setValue(steps)
            .addOnSuccessListener {

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it)

            }

    }

    /**
     * Reads steps.
     */
    fun getSteps(
        uid: String,
        date: String,
        callback: (Steps?) -> Unit
    ) {

        database.child("users")
            .child(uid)
            .child("steps")
            .child(date)
            .addListenerForSingleValueEvent(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    callback(snapshot.getValue(Steps::class.java))

                }

                override fun onCancelled(error: DatabaseError) {

                    callback(null)

                }

            })

    }

    /**
     * Updates current date's hydration amount.
     */
    fun updateHydration(
        uid: String,
        date: String,
        amount: Int,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {

        database.child("users")
            .child(uid)
            .child("hydration")
            .child(date)
            .child("amount")
            .setValue(amount)
            .addOnSuccessListener {

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it)

            }

    }

    /**
     * Delete hydration for specified date.
     */
    fun deleteHydration(
        uid: String,
        date: String,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {

        database.child("users")
            .child(uid)
            .child("hydration")
            .child(date)
            .removeValue()
            .addOnSuccessListener {

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it)

            }

    }

}