package game;

public class notebook extends Item {
	private boolean gotCode;

	public notebook(String n, Boolean c) {
		super(n, c);
		gotCode = false;
	}

	@Override
	public void read() {
		if (gotCode == false) {
			Game.print("you read the notebook and got a code");
			Item code = new Item("Code", true);
			Game.inventory.add(code);
			gotCode = true;
		}
		else{
			Game.print("code already aquired");
		}
	}
}
