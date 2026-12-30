import { useState } from 'react';
import { Button, StyleSheet, Text, View } from 'react-native';

export default function App() {
  const [count, setCount] = useState(0);

  return (
    <View style={styles.container}>
      <Text>Hello World – React Native</Text>
      <Text>Họ tên: Nguyễn Duy Bảo</Text>
      <Text>MSSV: 22090006</Text>
      <Text style={styles.count}>{count}</Text>
      <View style={styles.row}>
        <Button title="−" onPress={() => setCount(c => Math.max(0, c - 1))} />
        <Button title="Reset" onPress={() => setCount(0)} />
        <Button title="+" onPress={() => setCount(c => c + 1)} />
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, alignItems: 'center', justifyContent: 'center' },
  count: { fontSize: 56 },
  row: { flexDirection: 'row', gap: 12 },
});