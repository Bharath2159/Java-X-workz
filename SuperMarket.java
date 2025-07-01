class SuperMarket{
static String iceCreams[]={"venilla","Chocalate","Strawberry","Butter pecan","Cookie Dough","Mint chip","Butter Pecan","Lavender Honey","Peach Melba","Cardamom"};
static String perfumes[] = {"Chanel No. 5", "Dior Sauvage", "Gucci Bloom", "Tom Ford Black Orchid","Versace Eros", "Calvin Klein Euphoria", "Burberry Her", "Armani Code","YSL Libre", "Dolce & Gabbana Light Blue"};
static String[] groceries = {"Rice", "Wheat Flour", "Sugar", "Salt", "Pulses","Cooking Oil", "Tea", "Milk", "Spices", "Bread"};

static String[] cosmetics = {"Lipstick", "Foundation", "Eyeliner", "Mascara", "Compact Powder","Nail Polish", "Blush", "Primer", "BB Cream", "Makeup Remover"};
public static void main(String args[]){
System.out.println(iceCreams[0]+" "+iceCreams[1]+" "+iceCreams[2]+" "+iceCreams[3]+" "+iceCreams[4]+" "+iceCreams[5]+" "+iceCreams[6]+" "+iceCreams[7]+" "+iceCreams[8]+" "+iceCreams[9]);
System.out.println(perfumes[0] + "  " + perfumes[1] + " " + perfumes[2] + "  " +perfumes[3] + "  " + perfumes[4] + "  " + perfumes[5] + "  " +perfumes[6] + "  " + perfumes[7] + "  " + perfumes[8] + "  " +perfumes[9]);
System.out.println(groceries[0] + " " + groceries[1] + " " + groceries[2] + " " +groceries[3] + " " + groceries[4] + " " + groceries[5] + " " +groceries[6] + " " + groceries[7] + " " + groceries[8] + " " +groceries[9]);
System.out.println(cosmetics[0] + " " + cosmetics[1] + " " + cosmetics[2] + " " +cosmetics[3] + " " + cosmetics[4] + " " + cosmetics[5] + " " +cosmetics[6] + " " + cosmetics[7] + " " + cosmetics[8] + " " +cosmetics[9]);
 for(String ice:iceCreams){
		System.out.println(ice);
		
	}       
for(String perfume:perfumes){
		System.out.println(perfume);
		
	}
	for(String grocery:groceries){
		System.out.println(grocery);
		
	}
}

}