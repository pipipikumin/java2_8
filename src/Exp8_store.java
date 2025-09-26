
public class Exp8_store {

	public static void main(String[] args) {
		Exp8_food plane = new Exp8_food();
		
		plane.Name = "ハンバーガー";
		plane.value = 190;
		plane.calorie = 259;
		
		System.out.print("品名："+plane.Name+" ");
		System.out.print("値段："+plane.value+"円 ");
		System.out.println("カロリー："+plane.calorie+"kcal ");
		
		Exp8_food tsukimi = new Exp8_food();
		tsukimi.Name = "月見バーガー";
		tsukimi.value = 440;
		tsukimi.calorie = 401;
		
		System.out.print("品名："+tsukimi.Name+" ");
		System.out.print("値段："+tsukimi.value+"円 ");
		System.out.println("カロリー："+tsukimi.calorie+"kcal ");
		
		Exp8_food newProduct = new Exp8_food();
		
		System.out.print("品名："+newProduct.Name+" ");
		System.out.print("値段："+newProduct.value+"円 ");
		System.out.print("カロリー："+newProduct.calorie+"kcal ");
	}

}
