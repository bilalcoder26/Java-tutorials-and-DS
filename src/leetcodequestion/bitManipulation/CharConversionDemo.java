package leetcodequestion.bitManipulation;

public class CharConversionDemo {
    private char toLower(char ch){
        return (char)(ch | (1<<5));
    }
    private char toLowerSpecial(char ch){
        return (char)(ch | ' ');
    }
    private char toUpper(char ch){
        return (char)(ch & ~(1<<5));
    }
    private char toggleCase(char ch){
        return (char)(ch ^ (1<<5));
    }
    private char toggleSpecialCase(char ch){
        return (char)(ch ^ ' ');
    }

    public static void main(String[] args) {
        CharConversionDemo cc = new CharConversionDemo();
        System.out.println("lower : "+ cc.toLower('A'));
        System.out.println("upper : "+ cc.toUpper('a'));
        System.out.println("toggle : "+ cc.toggleCase('c'));
        System.out.println("toggleSpecialCase : " + cc.toggleSpecialCase('d'));
        System.out.println("toggle : "+ cc.toggleCase('M'));
        System.out.println("toLowerSpecial : "+ cc.toLowerSpecial('Z'));
    }
}
