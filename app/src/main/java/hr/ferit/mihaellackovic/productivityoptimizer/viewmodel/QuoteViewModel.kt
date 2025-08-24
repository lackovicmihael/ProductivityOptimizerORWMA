package hr.ferit.mihaellackovic.productivityoptimizer.viewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.toObject
import hr.ferit.mihaellackovic.productivityoptimizer.model.Quote
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class QuoteViewModel : ViewModel() {
    private val db = FirebaseFirestore.getInstance()
    private val quotesCollection = db.collection("quotes")

    private val _quotes = MutableStateFlow<List<Quote>>(emptyList())
    val quotes: StateFlow<List<Quote>> = _quotes

    init {
        fetchQuotes()
    }

    fun fetchQuotes() {
        quotesCollection.addSnapshotListener { snapshot, _ ->
            snapshot?.let {
                val quotesList = it.documents.mapNotNull { doc ->
                    val quote = doc.toObject<Quote>()
                    quote?.copy(id = doc.id)
                }.sortedByDescending { it.starred }
                _quotes.value = quotesList
            }
        }
    }

    fun addQuote(text: String, author: String) {
        val quote = Quote(text = text, author = author, starred = false)
        quotesCollection.add(quote)
    }

    fun deleteQuote(quote: Quote) {
        quotesCollection.document(quote.id).delete()
    }

    fun toggleStarQuote(quote: Quote) {
        val updatedQuote = quote.copy(starred = !quote.starred)
        quotesCollection.document(quote.id).update("starred", updatedQuote.starred)
    }
}
