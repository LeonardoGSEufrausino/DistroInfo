package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DistroController {

	private String os() {
		return System.getProperty("os.name").toLowerCase();
	}

	public void exibeDistro() {
		String operatingSystem = os();
		if (operatingSystem.contains("linux")) {
			try {
				@SuppressWarnings("deprecation")
				Process process = Runtime.getRuntime().exec("cat /etc/os-release");
				BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
				String line;
				while ((line = reader.readLine()) != null) {
					System.out.println(line);
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		} else {
			System.out.println("Este sistema operacional não é Linux.");
		}
	}
}
