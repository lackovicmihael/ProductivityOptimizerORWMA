package hr.ferit.mihaellackovic.productivityoptimizer.viewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore
import hr.ferit.mihaellackovic.productivityoptimizer.model.Quote
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class QuoteViewModel : ViewModel() {
    private val quotesCollection = FirebaseFirestore.getInstance().collection("quotes")

    private val _quotes = MutableStateFlow<List<Quote>>(emptyList())
    val quotes: StateFlow<List<Quote>> = _quotes

    init {
        quotesCollection.addSnapshotListener { snapshot, _ ->
            _quotes.value = snapshot?.mapNotNull { doc ->
                doc.toObject(Quote::class.java)?.copy(id = doc.id)
            }?.sortedByDescending { it.starred } ?: emptyList()
        }
    }

    fun addQuote(text: String, author: String) {
        quotesCollection.add(Quote(text = text.trim(), author = author.trim()))
    }

    fun deleteQuote(quote: Quote) {
        if (quote.id.isNotBlank()) quotesCollection.document(quote.id).delete()
    }

    fun toggleStarQuote(quote: Quote) {
        if (quote.id.isNotBlank()) {
            quotesCollection.document(quote.id).update("starred", !quote.starred)
        }
    }
}
