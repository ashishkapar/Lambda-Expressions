


fun main(){
    val coins: (Int) ->String  = { quantity ->
        "Coins received $quantity"
    }
    val cupCakes: (Int) ->String = {
        "Cupcakes received"
    }
    val treatOrTrickCoins = treatOrTreat(true,coins)
    val extraTreatsCakes = treatOrTreat(true,cupCakes)

    val noExtraTreats = treatOrTreat(true,null)
}


fun treatOrTreat(isTrick: Boolean, extraTreats: ((Int) -> String)?){
    if (isTrick){
        trick()
    }
    else{
        if (extraTreats!= null){
            extraTreats(5)
        }
        return treat()
    }
}


val trick: ()->Unit = {
    println("No Candies")
}

val treat: ()->Unit = {
    println("Take the Candies")
}