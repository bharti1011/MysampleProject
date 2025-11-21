package org.lang;
public class LanguageInfo extends StateDetails {
	private void tamilLanguage() {
		System.out.println("Language is Tamil");
	}
	private void englishLanguage() {
		System.out.println("Language is English");
	}
	private void hindiLanguage() {
		System.out.println("Language is Hindi");
	}
	public static void main(String[] args) {
		LanguageInfo li=new LanguageInfo();
		li.southIndia();
		li.tamilLanguage();
		li.englishLanguage();
		li.northIndia();
		li.hindiLanguage();
		
	}
	
}
