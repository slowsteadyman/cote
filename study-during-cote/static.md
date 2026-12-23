# static

static 변수/메서드는 객체 생성 없이 사용이 가능하다. 왜냐하면 객체에 속하는게 아니라 클래스에 속하기 때문이다. static 메서드에서는 메서드 바깥의 non-static 변수에는 접근 불가능하다. 왜냐하면 어떤 객체의 non-static 변수인지 알 수 없기 때문이다. 그래서 코딩테스트에서 static main() 안에서 매개변수 사용을 줄이기 위해 전역 변수를 사용하려 한다면 Main class 안에 static 변수로 만들어줘야만 접근 가능하다. 그리고 모든 객체는 같은 static 변수를 공유한다.

static 클래스 같은 경우 언제 사용하냐면 빌더 패턴의 내부 중첩 스태틱 클래스로 많이 사용한다. 왜냐하면 static class는 외부 클래스 객체를 만들지 않고도 바로 사용이 가능하기 때문이다. 예를 들어 pizza 클래스 안에 pizzaBuilder가 있을때 빌더를 사용해서 피자를 만들어야 하는데, pizza 객체를 생성할 필요는 없기 때문이다. 그리고 스태틱 클래스 안의 변수라고 해서 스태틱 변수인 것은 아니다.

## 피자 빌더 패턴 예시

```java
public class Pizza {
    private final int size;
    private final boolean cheese;
    private final boolean pepperoni;

    private Pizza(Builder b) {
        this.size = b.size;
        this.cheese = b.cheese;
        this.pepperoni = b.pepperoni;
    }

    public static class Builder {
        private int size;
        private boolean cheese;
        private boolean pepperoni;

        public Builder size(int size) { this.size = size; return this; }
        public Builder cheese(boolean v) { this.cheese = v; return this; }
        public Builder pepperoni(boolean v) { this.pepperoni = v; return this; }

        public Pizza build() { return new Pizza(this); }
    }
}
```

사용:

```java
Pizza pizza = new Pizza.Builder()
    .size(12)
    .cheese(true)
    .pepperoni(false)
    .build();
```
