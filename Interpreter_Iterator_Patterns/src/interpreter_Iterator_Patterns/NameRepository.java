package interpreter_Iterator_Patterns;

public class NameRepository implements Container {

    public String[] names = {"Amit", "Ria", "John"};

    @Override
    public Iterator getIterator() {
        return new NameIterator();
    }

    // Inner Class Iterator
    private class NameIterator implements Iterator {
        int index = 0;

        @Override
        public boolean hasNext() {
            return index < names.length;
        }

        @Override
        public Object next() {
            if(hasNext()) {
                return names[index++];
            }
            return null;
        }
    }
}
