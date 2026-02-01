package methods;

public interface IMyArray<E> {
    boolean add(E obj);

    boolean add(int index, E obj);

    E get(int index);

    int size();

    int indexOf(E obj);

    int lastIndexOF(E obj);

    E remove(int index);

    boolean remove(E obj);

    // return obj !=null && indexOf(obj)>=0?remove(index)!=null
    // :obj ==null && indexOf(obj)>=0? remove(index)==null:false;
    boolean contains(E obj);

    Object[] toArray();


}
