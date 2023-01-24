package hr.ferit.dorastern.tea

data class TeaData(


    var imageUrl: String? = null,
    var name: String? = null,
    var description: String? = "No description",
    var type: String?=null,
    var comment: String?= "No comment",
    var rating: Double? = null,
    var ingerdients: Array<String>?= null,
    var date: String?=null,

    var id: String? = null
)
