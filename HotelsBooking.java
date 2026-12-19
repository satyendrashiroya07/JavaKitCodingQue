import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class HotelsBooking
{
    private static List<String> rooms = List.of(
            "0A", "0B", "0C", "0D", "0E", "0F", "0G", "0H", "0I", "0J", "0K", "0L", "0M",
            "0N", "0O", "0P", "0Q", "0R", "0S", "0T", "0U", "0V", "0W", "0X", "0Y", "0Z",
            "1A", "1B", "1C", "1D", "1E", "1F", "1G", "1H", "1I", "1J", "1K", "1L", "1M",
            "1N", "1O", "1P", "1Q", "1R", "1S", "1T", "1U", "1V", "1W", "1X", "1Y", "1Z",
            "2A", "2B", "2C", "2D", "2E", "2F", "2G", "2H", "2I", "2J", "2K", "2L", "2M",
            "2N", "2O", "2P", "2Q", "2R", "2S", "2T", "2U", "2V", "2W", "2X", "2Y", "2Z",
            "3A", "3B", "3C", "3D", "3E", "3F", "3G", "3H", "3I", "3J", "3K", "3L", "3M",
            "3N", "3O", "3P", "3Q", "3R", "3S", "3T", "3U", "3V", "3W", "3X", "3Y", "3Z",
            "4A", "4B", "4C", "4D", "4E", "4F", "4G", "4H", "4I", "4J", "4K", "4L", "4M",
            "4N", "4O", "4P", "4Q", "4R", "4S", "4T", "4U", "4V", "4W", "4X", "4Y", "4Z",
            "5A", "5B", "5C", "5D", "5E", "5F", "5G", "5H", "5I", "5J", "5K", "5L", "5M",
            "5N", "5O", "5P", "5Q", "5R", "5S", "5T", "5U", "5V", "5W", "5X", "5Y", "5Z",
            "6A", "6B", "6C", "6D", "6E", "6F", "6G", "6H", "6I", "6J", "6K", "6L", "6M",
            "6N", "6O", "6P", "6Q", "6R", "6S", "6T", "6U", "6V", "6W", "6X", "6Y", "6Z",
            "7A", "7B", "7C", "7D", "7E", "7F", "7G", "7H", "7I", "7J", "7K", "7L", "7M",
            "7N", "7O", "7P", "7Q", "7R", "7S", "7T", "7U", "7V", "7W", "7X", "7Y", "7Z",
            "8A", "8B", "8C", "8D", "8E", "8F", "8G", "8H", "8I", "8J", "8K", "8L", "8M",
            "8N", "8O", "8P", "8Q", "8R", "8S", "8T", "8U", "8V");
    private static Map<String, String> bookingListMap = new LinkedHashMap<>();
    private static int totalCoins = 0;
    private final static List<String> menu = List.of(
            "Hotel Management System", "Book a Room", "Checkout a Room", "Print all Rooms", "Show Total Coins",
            "Show Active Bookings", "Show Booked Rooms with Customers", "Check Room Availability",
            "Get Customer Name by Room ID", "Exit");


    public static List<String> getMenu()
    {
            return menu;
    }


    public static String bookings(String id, String name)
    {
        if(bookingListMap.containsKey(id) || bookingListMap.containsValue(name))
        {
            throw new RuntimeException(id+ " Room have booked by " + name);
        }
        bookingListMap.put(id,name);
        totalCoins++;

        return "Booking Successful Room Number " + id + " for " + name;
    }


    public static void printRooms()
    {
        for (String s: rooms)
        {
            if (bookingListMap.containsKey(s))
            {
                System.out.println(s+ " (Booked)");
            }
            else
            {
                System.out.println(s+ " (Vacant)");
            }
        }
    }


    public static int getTotalCoins()
    {
        return totalCoins;
    }


    public static int getActiveBookings()
    {
        return bookingListMap.size();
    }


    public static void getBookedRooms()
    {
        for(Map.Entry<String,String> m: bookingListMap.entrySet())
        {
            System.out.println(m.getKey()+" -> "+m.getValue());
        }
    }


    public static String checkoutRoom(String id)
    {
        if(bookingListMap.containsKey(id))
        {
            bookingListMap.remove(id);
            return "Successful checkout for "+ id;
        }
        return id+ " Room is already Vacant";
    }


    public static String checkRoomAvailability(String id)
    {
        if(bookingListMap.containsKey(id))
        {
            return "This Room " + id+ " is already booked.";
        }
        else
        {
            return "Room is available.";
        }
    }


    public static String getCostomerName(String id)
    {
        if(bookingListMap.containsKey(id))
        {
            return bookingListMap.get(id);
        }
        return "Not Exist";
    }


    public static void main(String args[])
    {
        // Menu details
        List<String> menu = getMenu();
        int c = 0;
        for(String st: menu)
        {
            if(c == 0)
            {
                System.out.println(st+":");
                c++;
            }
            else
            {
                System.out.println(c+". "+st);
                c++;
            }
        }

        //check all rooms
        //printRooms();

        // Booking Area
        String str = bookings("1B", "Shyam");
        System.out.println(str);
        String str1 = bookings("9B", "Diksha");
        System.out.println(str1);
        String str2 = bookings("8C", "Sattu");
        System.out.println(str2);
        String str3 = bookings("1G", "Madhu");
        System.out.println(str3);
        String str4 = bookings("2Z", "Bhumi");
        System.out.println(str4);
        String str5 = bookings("2A", "Anjali");
        System.out.println(str5);

        //total coins
        System.out.println(getTotalCoins());

        //total booking
        System.out.println(getActiveBookings());

        // Get Booking details for the hotel
        getBookedRooms();

        //checkout
        System.out.println(checkoutRoom("1G"));

        // Get Booking details for the hotel
        getBookedRooms();

        //check room is avalable or not
        System.out.println(checkRoomAvailability("4c"));

        //Name of the guest
        System.out.println(getCostomerName("2A"));
        System.out.println(getCostomerName("8c"));

        //check all rooms
        printRooms();
    }
}