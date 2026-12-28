# deque

deque는 앞과 뒤가 다 뚫려있는 자료구조 즉 스택과 큐가 합쳐져 있다고 생각하면 편하다.
예외를 반환하지 않는 안전한 메서드로는 앞뒤삽입에 offerFirst/Last가 있고
앞뒤삭제에 pollFirst/Last 앞뒤조회에 peekFirst/Last가 있다.

## deque 인터페이스

```Deque<> q = new ArrayDeque<>()```에서 deque로 선언하는 이유는
deque의 메서드만 사용하기 위함이다. deque는 인터페이스, arrayDeque는 구현체인데,
arrayDeque로 선언하면 필요없는 메서드까지 전부 쓸 수 있게 된다.
약간 부모 자식 상속 관계와 비슷한데, ```Animal animal = new Dog()```처럼
부모로 선언하면 animal의 메서드만 사용할 수 있다.