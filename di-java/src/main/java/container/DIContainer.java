package container;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

public class DIContainer {

	private final Map<Class<?>, Class<?>> bindings = new HashMap<>();

	private final Map<Class<?>, Object> singletons = new HashMap<>();


	/**
	 * 바인딩 (인터페이스 & 구현 클래스)
	 */
	public <T> void bind(Class<T> interfaceType, Class<? extends T> implementationType) {
		bindings.put(interfaceType, implementationType);
	}

	/**
	 * 싱글톤 관리
	 */
	public <T> T getInstance(Class<T> type) {
		if (singletons.containsKey(type)) { // 기존에 생성된 싱글톤 있을 경우 -> 반환
			return (T) singletons.get(type);
		}

		Class<?> implementationType = bindings.getOrDefault(type, type); // 실제 구현체 (클래스)

		T instance = createInstance(implementationType); // 인스턴스 생성

		singletons.put(type, instance); // 캐싱

		return instance;
	}

	private <T> T createInstance(Class<?> clazz) {
		try {
			Constructor<?>[] constructors = clazz.getDeclaredConstructors(); // 생성자 조회

			if (constructors.length == 0) {
				throw new RuntimeException("존재하지 않는 생성자입니다. -> " + clazz.getName());
			}

			Constructor<?> constructor = constructors[0];
			Class<?>[] parameterTypes = constructor.getParameterTypes();

			// 파라미터 인스턴스 생성 (재귀 호출)
			Object[] params = new Object[parameterTypes.length];

			for (int i = 0; i < parameterTypes.length; i++) {
				params[i] = getInstance(parameterTypes[i]);
			}

			// 인스턴스 생성
			return (T) constructor.newInstance(params);

		} catch (Exception e) {
			throw new RuntimeException("인스턴스 생성 실패 -> " + clazz.getName(), e);
		}
	}

}

