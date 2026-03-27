//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your first word:");
    String firstWord = sc.nextLine();
    System.out.println("Enter your second word:");
    String secondWord = sc.nextLine();
    firstWord = firstWord.toLowerCase();
    secondWord = secondWord.toLowerCase();

    if (secondWord.length() != firstWord.length()) {
        System.out.println("This is not Anagram");
        return;
    }
    char[] firstArray = firstWord.toCharArray();
    char[] secondArray = secondWord.toCharArray();
    Arrays.sort(firstArray);
    Arrays.sort(secondArray);
    if (Arrays.equals(firstArray, secondArray)) {
        System.out.println("This is Anagram");

    }else {
        System.out.println("This is not Anagram");
    }




}
