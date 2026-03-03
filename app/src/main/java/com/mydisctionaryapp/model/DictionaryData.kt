package com.mydisctionaryapp.model

data class DictionaryData(
    val word : String,
    val phonetic : String?,
    val meanings : List<Meaning>
)

data class Meaning(
    val partOfSpeech : String,
    val definition : List<Definition>,
    val synonyms : List<String>?,
    val antonyms : List<String>?
)

data class Definition(
    val definition : String,
    val example : String
)