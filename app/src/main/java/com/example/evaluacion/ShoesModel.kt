package com.example.evaluacion

data class ShoesModel(
    val id: Int,
    val nombre: String,
    val urlImage: String,
    val precio: Double
)

fun returnShoeList(): List<ShoesModel> {
    return listOf(
        ShoesModel(
            1,
            "Nike Air Max 270",
            "https://cdn-images.farfetch-contents.com/14/01/92/33/14019233_18153945_1000.jpg",
            199.99
        ),
        ShoesModel(
            2,
            "Adidas Superstar",
            "https://media.falabella.com/falabellaCL/80060044_1/w=1200,h=1200,fit=pad",
            149.99
        ),
        ShoesModel(
            3,
            "Puma Smash V2",
            "https://images.unsplash.com/photo-1608231387042-66d1773070a5",
            129.99
        ),
        ShoesModel(
            4,
            "Reebok Classic Leather",
            "https://reebokcl.vtexassets.com/arquivos/ids/1212670/100209522_1.jpg?v=638726601863500000",
            119.99
        ),
        ShoesModel(
            5,
            "New Balance 574",
            "https://nb.scene7.com/is/image/NB/ml574evn_nb_02_i",
            179.99
        ),
        ShoesModel(
            6,
            "Converse Chuck Taylor",
            "https://rimage.ripley.cl/home.ripley/Attachment/WOP/1/2000342698635/full_image-2000342698635",
            99.99
        ),
        ShoesModel(
            7,
            "Vans Old Skool",
            "https://www.blockstore.cl/cdn/shop/products/Zapatilla-Vans-Old-Skool-Unisex-Negro-Vans-1182545.jpg?v=1762352283&width=1280",
            109.99
        ),
        ShoesModel(
            8,
            "Fila Street Fit",
            "https://home.ripley.cl/store/Attachment/WOP/D317/2000396742155/2000396742155_2.jpg",
            89.99
        ),
        ShoesModel(
            9,
            "ASICS Gel-NYC",
            "https://asicsclnew.vteximg.com.br/arquivos/ids/516246-1000-1000/1203A383_113_SR_RT_GLB.jpg",
            159.99
        ),
        ShoesModel(
            10,
            "Under Armour Sport",
            "https://underarmour.scene7.com/is/image/Underarmour/3024590-001_DEFAULT",
            169.99
        )
    )
}