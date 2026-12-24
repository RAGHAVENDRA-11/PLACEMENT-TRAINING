import java.util.*;
public class buildinfunc {
    //all build in functions of stringbuilder and stringbuffer
    public static void main(String[] args) {

        // STRING BUILDER
        System.out.println("===== STRING BUILDER =====");

        StringBuilder sb = new StringBuilder("Hello");

        System.out.println("Original String: " + sb);

        // 1. append()
        sb.append(" World");
        System.out.println("append(): " + sb);

        // 2. insert()
        sb.insert(5, " Java");
        System.out.println("insert(): " + sb);

        // 3. replace()
        sb.replace(0, 5, "Hi");
        System.out.println("replace(): " + sb);

        // 4. delete()
        sb.delete(0, 3);
        System.out.println("delete(): " + sb);

        // 5. deleteCharAt()
        sb.deleteCharAt(0);
        System.out.println("deleteCharAt(): " + sb);

        // 6. reverse()
        sb.reverse();
        System.out.println("reverse(): " + sb);

        // 7. length()
        System.out.println("length(): " + sb.length());

        // 8. capacity()
        System.out.println("capacity(): " + sb.capacity());

        // 9. charAt()
        System.out.println("charAt(0): " + sb.charAt(0));

        // 10. setCharAt()
        sb.setCharAt(0, 'A');
        System.out.println("setCharAt(): " + sb);

        // 11. substring()
        System.out.println("substring(): " + sb.substring(0, 3));

        // 12. indexOf()
        System.out.println("indexOf(): " + sb.indexOf("a"));

        // 13. lastIndexOf()
        System.out.println("lastIndexOf(): " + sb.lastIndexOf("a"));

        // 14. ensureCapacity()
        sb.ensureCapacity(50);
        System.out.println("ensureCapacity(): " + sb.capacity());

        // 15. trimToSize()
        sb.trimToSize();
        System.out.println("trimToSize(): " + sb.capacity());

        // 16. setLength()
        sb.setLength(3);
        System.out.println("setLength(): " + sb);


        // STRING BUFFER
        System.out.println("\n===== STRING BUFFER =====");

        StringBuffer sf = new StringBuffer("Hello");

        System.out.println("Original String: " + sf);

        // 1. append()
        sf.append(" World");
        System.out.println("append(): " + sf);

        // 2. insert()
        sf.insert(5, " Java");
        System.out.println("insert(): " + sf);

        // 3. replace()
        sf.replace(0, 5, "Hi");
        System.out.println("replace(): " + sf);

        // 4. delete()
        sf.delete(0, 3);
        System.out.println("delete(): " + sf);

        // 5. deleteCharAt()
        sf.deleteCharAt(0);
        System.out.println("deleteCharAt(): " + sf);

        // 6. reverse()
        sf.reverse();
        System.out.println("reverse(): " + sf);

        // 7. length()
        System.out.println("length(): " + sf.length());

        // 8. capacity()
        System.out.println("capacity(): " + sf.capacity());

        // 9. charAt()
        System.out.println("charAt(0): " + sf.charAt(0));

        // 10. setCharAt()
        sf.setCharAt(0, 'A');
        System.out.println("setCharAt(): " + sf);

        // 11. substring()
        System.out.println("substring(): " + sf.substring(0, 3));

        // 12. indexOf()
        System.out.println("indexOf(): " + sf.indexOf("a"));

        // 13. lastIndexOf()
        System.out.println("lastIndexOf(): " + sf.lastIndexOf("a"));

        // 14. ensureCapacity()
        sf.ensureCapacity(50);
        System.out.println("ensureCapacity(): " + sf.capacity());

        // 15. trimToSize()
        sf.trimToSize();
        System.out.println("trimToSize(): " + sf.capacity());

        // 16. setLength()
        sf.setLength(3);
        System.out.println("setLength(): " + sf);
    }
}
