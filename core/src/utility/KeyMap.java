package utility;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import com.badlogic.gdx.Input.Keys;

public class KeyMap {
	private int left;
	private int jump;
    private int right;
    private int attack;

	public KeyMap(final String path) {
		this.keyGetter(path);
		
	}
	
	private void keyGetter(final String path) {
		BufferedReader reader = null;
    try {
        reader = new BufferedReader(new FileReader("../core/assets/keyfile/"
        						+ path + ".txt"));
	} catch (FileNotFoundException e) {
		e.printStackTrace();
	}
		try {
			System.out.println("carico i tasti");
			this.left = Keys.valueOf(reader.readLine());
			this.jump = Keys.valueOf(reader.readLine());
			this.right = Keys.valueOf(reader.readLine());
			this.attack = Keys.valueOf(reader.readLine());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private int translator(final String readLine) {
		final int costDiff = 36;
		String string = readLine.toLowerCase();
		
		//System.out.println(readLine+"->"+Integer.parseInt(string));
		
		if (string.length() == 1) {
			if (string.charAt(0) >= 'A'
				&& string.charAt(0) <= 'Z') {
				System.out.println(Integer.parseInt(string) - costDiff);
				return Integer.parseInt(string) - costDiff;
			}
		}else if (string == "LEFT") {
			return 1;
		}else if (string == "UP") {
			return 3;
		}else if (string == "RIGHT") {
			return 2;
		}
		return 0;
	}

	public int getLeft() {
		return this.left;
	}

	public int getJump() {
		return this.jump;
	}

	public int getRight() {
		return this.right;
	}

	public int getAttack() {
		return this.attack;
	}
}
