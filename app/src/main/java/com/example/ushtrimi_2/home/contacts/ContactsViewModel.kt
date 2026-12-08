package com.example.ushtrimi_2.home.contacts

import androidx.lifecycle.ViewModel

class ContactsViewModel : ViewModel() {
    private val contactsRepo = ContactsRepo()

    // Krijohet vetëm një herë, kur krijohet ViewModel-i.
    // ID-të (UUID) mbeten të njëjta edhe pas recomposition ose rrotullimit të ekranit.
    val contacts: List<ContactsUIModel> = contactsRepo.getContacts()
}
