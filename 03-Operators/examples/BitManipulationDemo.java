/**
 * BitManipulationDemo - Advanced bit manipulation examples
 * 
 * This program demonstrates practical applications of bitwise operators:
 * - Permission systems using bit flags
 * - Color manipulation and conversion
 * - Network address calculations
 * - Performance optimizations
 * - Encryption basics
 * - Data compression techniques
 */

public class BitManipulationDemo {
    
    // Permission flags
    private static final int READ = 1;    // 001
    private static final int WRITE = 2;   // 010
    private static final int EXECUTE = 4; // 100
    
    public static void main(String[] args) {
        System.out.println("=== Bit Manipulation Demo ===\n");
        
        // Permission system
        demonstratePermissionSystem();
        
        // Color manipulation
        demonstrateColorManipulation();
        
        // Network calculations
        demonstrateNetworkCalculations();
        
        // Performance tricks
        demonstratePerformanceTricks();
        
        // Simple encryption
        demonstrateSimpleEncryption();
        
        // Data validation
        demonstrateDataValidation();
    }
    
    /**
     * Demonstrates permission system using bit flags
     */
    static void demonstratePermissionSystem() {
        System.out.println("1. Permission System with Bit Flags:");
        
        // Set permissions
        int userPermissions = READ | WRITE;        // User can read and write
        int adminPermissions = READ | WRITE | EXECUTE; // Admin can do everything
        
        System.out.println("User permissions: " + toBinary(userPermissions) + " (" + userPermissions + ")");
        System.out.println("Admin permissions: " + toBinary(adminPermissions) + " (" + adminPermissions + ")");
        
        // Check permissions
        System.out.println("\nPermission checks:");
        System.out.println("User can read: " + hasPermission(userPermissions, READ));
        System.out.println("User can write: " + hasPermission(userPermissions, WRITE));
        System.out.println("User can execute: " + hasPermission(userPermissions, EXECUTE));
        
        System.out.println("Admin can read: " + hasPermission(adminPermissions, READ));
        System.out.println("Admin can write: " + hasPermission(adminPermissions, WRITE));
        System.out.println("Admin can execute: " + hasPermission(adminPermissions, EXECUTE));
        
        // Modify permissions
        System.out.println("\nModifying permissions:");
        userPermissions |= EXECUTE; // Add execute permission
        System.out.println("Added execute to user: " + toBinary(userPermissions));
        
        userPermissions &= ~WRITE; // Remove write permission
        System.out.println("Removed write from user: " + toBinary(userPermissions));
        
        userPermissions ^= READ; // Toggle read permission
        System.out.println("Toggled read for user: " + toBinary(userPermissions));
        
        System.out.println();
    }
    
    /**
     * Checks if a permission is set
     */
    private static boolean hasPermission(int permissions, int permission) {
        return (permissions & permission) != 0;
    }
    
    /**
     * Demonstrates color manipulation using bitwise operations
     */
    static void demonstrateColorManipulation() {
        System.out.println("2. Color Manipulation:");
        
        // RGB color (0xFF336699 - blue-ish color)
        int color = 0xFF336699;
        
        // Extract color components
        int alpha = (color >> 24) & 0xFF;
        int red = (color >> 16) & 0xFF;
        int green = (color >> 8) & 0xFF;
        int blue = color & 0xFF;
        
        System.out.println("Original color: 0x" + Integer.toHexString(color));
        System.out.println("  Alpha: " + alpha + " (0x" + Integer.toHexString(alpha) + ")");
        System.out.println("  Red: " + red + " (0x" + Integer.toHexString(red) + ")");
        System.out.println("  Green: " + green + " (0x" + Integer.toHexString(green) + ")");
        System.out.println("  Blue: " + blue + " (0x" + Integer.toHexString(blue) + ")");
        
        // Create new color
        int newColor = (alpha << 24) | (red << 16) | (green << 8) | blue;
        System.out.println("Reconstructed: 0x" + Integer.toHexString(newColor));
        
        // Color manipulation
        int brighterColor = increaseBrightness(color, 50);
        System.out.println("Brighter: 0x" + Integer.toHexString(brighterColor));
        
        int darkerColor = decreaseBrightness(color, 50);
        System.out.println("Darker: 0x" + Integer.toHexString(darkerColor));
        
        // Convert to grayscale
        int grayColor = toGrayscale(color);
        System.out.println("Grayscale: 0x" + Integer.toHexString(grayColor));
        
        System.out.println();
    }
    
    /**
     * Increases color brightness
     */
    private static int increaseBrightness(int color, int amount) {
        int alpha = (color >> 24) & 0xFF;
        int red = Math.min(255, ((color >> 16) & 0xFF) + amount);
        int green = Math.min(255, ((color >> 8) & 0xFF) + amount);
        int blue = Math.min(255, (color & 0xFF) + amount);
        
        return (alpha << 24) | (red << 16) | (green << 8) | blue;
    }
    
    /**
     * Decreases color brightness
     */
    private static int decreaseBrightness(int color, int amount) {
        int alpha = (color >> 24) & 0xFF;
        int red = Math.max(0, ((color >> 16) & 0xFF) - amount);
        int green = Math.max(0, ((color >> 8) & 0xFF) - amount);
        int blue = Math.max(0, (color & 0xFF) - amount);
        
        return (alpha << 24) | (red << 16) | (green << 8) | blue;
    }
    
    /**
     * Converts color to grayscale
     */
    private static int toGrayscale(int color) {
        int alpha = (color >> 24) & 0xFF;
        int red = (color >> 16) & 0xFF;
        int green = (color >> 8) & 0xFF;
        int blue = color & 0xFF;
        
        // Weighted average for perceived brightness
        int gray = (int)(0.299 * red + 0.587 * green + 0.114 * blue);
        
        return (alpha << 24) | (gray << 16) | (gray << 8) | gray;
    }
    
    /**
     * Demonstrates network address calculations
     */
    static void demonstrateNetworkCalculations() {
        System.out.println("3. Network Address Calculations:");
        
        // IP address as integer
        int ipAddress = 0xC0A80101; // 192.168.1.1
        
        // Extract octets
        int octet1 = (ipAddress >> 24) & 0xFF;
        int octet2 = (ipAddress >> 16) & 0xFF;
        int octet3 = (ipAddress >> 8) & 0xFF;
        int octet4 = ipAddress & 0xFF;
        
        System.out.println("IP Address: " + octet1 + "." + octet2 + "." + octet3 + "." + octet4);
        System.out.println("As integer: 0x" + Integer.toHexString(ipAddress) + " (" + ipAddress + ")");
        
        // Subnet mask
        int subnetMask = 0xFFFFFF00; // 255.255.255.0
        
        // Calculate network address
        int networkAddress = ipAddress & subnetMask;
        System.out.println("Network Address: " + intToIP(networkAddress));
        
        // Calculate broadcast address
        int broadcastAddress = networkAddress | ~subnetMask;
        System.out.println("Broadcast Address: " + intToIP(broadcastAddress));
        
        // Calculate number of hosts
        int numHosts = ~subnetMask & 0xFFFFFFFF;
        System.out.println("Number of hosts: " + (numHosts - 1)); // -1 for network and broadcast
        
        // Check if two IPs are in same network
        int ip2 = 0xC0A80102; // 192.168.1.2
        boolean sameNetwork = (ipAddress & subnetMask) == (ip2 & subnetMask);
        System.out.println("192.168.1.1 and 192.168.1.2 in same network: " + sameNetwork);
        
        System.out.println();
    }
    
    /**
     * Converts integer to IP address string
     */
    private static String intToIP(int ip) {
        return ((ip >> 24) & 0xFF) + "." + 
               ((ip >> 16) & 0xFF) + "." + 
               ((ip >> 8) & 0xFF) + "." + 
               (ip & 0xFF);
    }
    
    /**
     * Demonstrates performance tricks using bitwise operations
     */
    static void demonstratePerformanceTricks() {
        System.out.println("4. Performance Tricks:");
        
        // Check if number is even
        int number = 42;
        boolean isEvenModulo = (number % 2) == 0;
        boolean isEvenBitwise = (number & 1) == 0;
        
        System.out.println("Number: " + number);
        System.out.println("Even (modulo): " + isEvenModulo);
        System.out.println("Even (bitwise): " + isEvenBitwise);
        
        // Check if power of 2
        int powerOf2 = 16;
        boolean isPowerOf2 = (powerOf2 > 0) && ((powerOf2 & (powerOf2 - 1)) == 0);
        System.out.println("\n" + powerOf2 + " is power of 2: " + isPowerOf2);
        
        // Absolute value without branching
        int negativeNumber = -42;
        int absBitwise = (negativeNumber ^ (negativeNumber >> 31)) - (negativeNumber >> 31);
        int absMath = Math.abs(negativeNumber);
        
        System.out.println("\nAbsolute value of " + negativeNumber + ":");
        System.out.println("Bitwise: " + absBitwise);
        System.out.println("Math.abs: " + absMath);
        
        // Swap without temporary variable
        int a = 15, b = 27;
        System.out.println("\nSwap without temp variable:");
        System.out.println("Before: a = " + a + ", b = " + b);
        
        a ^= b;
        b ^= a;
        a ^= b;
        
        System.out.println("After: a = " + a + ", b = " + b);
        
        // Fast multiplication/division by powers of 2
        int multiply = 25;
        int fastMultiply = multiply << 2; // * 4
        int fastDivide = multiply >> 2;  // / 4
        
        System.out.println("\nFast multiply/divide by powers of 2:");
        System.out.println(multiply + " * 4 = " + fastMultiply + " (using << 2)");
        System.out.println(multiply + " / 4 = " + fastDivide + " (using >> 2)");
        
        System.out.println();
    }
    
    /**
     * Demonstrates simple encryption using XOR
     */
    static void demonstrateSimpleEncryption() {
        System.out.println("5. Simple XOR Encryption:");
        
        String message = "Hello World";
        char key = 'K'; // Encryption key
        
        System.out.println("Original: " + message);
        System.out.println("Key: " + key);
        
        // Encrypt
        char[] encrypted = new char[message.length()];
        for (int i = 0; i < message.length(); i++) {
            encrypted[i] = (char)(message.charAt(i) ^ key);
        }
        String encryptedStr = new String(encrypted);
        System.out.println("Encrypted: " + encryptedStr);
        
        // Decrypt
        char[] decrypted = new char[encrypted.length()];
        for (int i = 0; i < encrypted.length; i++) {
            decrypted[i] = (char)(encrypted[i] ^ key);
        }
        String decryptedStr = new String(decrypted);
        System.out.println("Decrypted: " + decryptedStr);
        
        System.out.println();
    }
    
    /**
     * Demonstrates data validation using bitwise operations
     */
    static void demonstrateDataValidation() {
        System.out.println("6. Data Validation:");
        
        // Validate byte value (0-255)
        int testValue = 300;
        boolean isValidByte = (testValue & 0xFF) == testValue;
        System.out.println("Value " + testValue + " fits in byte: " + isValidByte);
        
        // Count set bits (population count)
        int num = 42; // Binary: 101010
        int bitCount = Integer.bitCount(num);
        System.out.println("\nNumber of set bits in " + num + " (" + toBinary(num) + "): " + bitCount);
        
        // Manual bit count
        int manualCount = 0;
        int temp = num;
        while (temp != 0) {
            manualCount += temp & 1;
            temp >>= 1;
        }
        System.out.println("Manual count: " + manualCount);
        
        // Find rightmost set bit
        int rightmostSetBit = num & -num;
        System.out.println("Rightmost set bit: " + rightmostSetBit + " (" + toBinary(rightmostSetBit) + ")");
        
        // Clear rightmost set bit
        int cleared = num & (num - 1);
        System.out.println("After clearing rightmost bit: " + cleared + " (" + toBinary(cleared) + ")");
        
        // Round up to next power of 2
        int roundUp = Integer.highestOneBit(num) << 1;
        if (roundUp == 0) roundUp = 1;
        System.out.println("Next power of 2 after " + num + ": " + roundUp);
        
        System.out.println();
    }
    
    /**
     * Converts integer to binary string with leading zeros
     */
    private static String toBinary(int n) {
        return String.format("%32s", Integer.toBinaryString(n)).replace(' ', '0');
    }
    
    /**
     * Demonstrates advanced bit manipulation techniques
     */
    static void demonstrateAdvancedTechniques() {
        System.out.println("7. Advanced Techniques:");
        
        // Gray code conversion
        int number = 15;
        int grayCode = number ^ (number >> 1);
        System.out.println("Gray code of " + number + ": " + grayCode + " (" + toBinary(grayCode) + ")");
        
        // Reverse bits
        int reversed = reverseBits(number);
        System.out.println("Reverse bits of " + number + ": " + reversed + " (" + toBinary(reversed) + ")");
        
        // Rotate bits left
        int rotateLeft = rotateLeft(number, 4);
        System.out.println("Rotate left " + number + " by 4: " + rotateLeft + " (" + toBinary(rotateLeft) + ")");
        
        // Rotate bits right
        int rotateRight = rotateRight(number, 4);
        System.out.println("Rotate right " + number + " by 4: " + rotateRight + " (" + toBinary(rotateRight) + ")");
        
        // Check if palindrome in binary
        boolean isBinaryPalindrome = isBinaryPalindrome(number);
        System.out.println("Is " + number + " binary palindrome: " + isBinaryPalindrome);
        
        System.out.println();
    }
    
    /**
     * Reverses bits in an integer
     */
    private static int reverseBits(int n) {
        int reversed = 0;
        for (int i = 0; i < 32; i++) {
            reversed = (reversed << 1) | (n & 1);
            n >>= 1;
        }
        return reversed;
    }
    
    /**
     * Rotates bits left by n positions
     */
    private static int rotateLeft(int n, int rotation) {
        rotation %= 32;
        return (n << rotation) | (n >>> (32 - rotation));
    }
    
    /**
     * Rotates bits right by n positions
     */
    private static int rotateRight(int n, int rotation) {
        rotation %= 32;
        return (n >>> rotation) | (n << (32 - rotation));
    }
    
    /**
     * Checks if number is binary palindrome
     */
    private static boolean isBinaryPalindrome(int n) {
        int original = n;
        int reversed = reverseBits(n) >>> (32 - Integer.numberOfTrailingZeros(original) - Integer.numberOfLeadingZeros(original));
        return original == reversed;
    }
}
