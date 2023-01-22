package hr.ferit.dorastern.tea

data class TeaData(


    var imageUrl: String? = null,
    var name: String? = null,
    var description: String? = null,
    var type: String?=null,
    var comment: String?= null,
    var rating: Double? = null,
    var ingerdients: Array<String>?= null,

    var id: String? = null
)
