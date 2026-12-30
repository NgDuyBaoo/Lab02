import 'package:flutter/material.dart';

void main() => runApp(const MaterialApp(home: CounterScreen()));

class CounterScreen extends StatefulWidget {
  const CounterScreen({super.key});

  @override
  State<CounterScreen> createState() => _CounterScreenState();
}

class _CounterScreenState extends State<CounterScreen> {
  int count = 0;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            const Text('Hello World – Flutter'),
            const Text('Họ tên: Nguyễn Duy Bảo'),
            const Text('MSSV: 22090006'),
            Text('$count', style: const TextStyle(fontSize: 56)),
            Row(
              mainAxisAlignment: MainAxisAlignment.center,
              spacing: 12,
              children: [
                ElevatedButton(
                  onPressed: () => setState(() { if (count > 0) count--; }),
                  child: const Text('−'),
                ),
                ElevatedButton(
                  onPressed: () => setState(() => count = 0),
                  child: const Text('Reset'),
                ),
                ElevatedButton(
                  onPressed: () => setState(() => count++),
                  child: const Text('+'),
                ),
              ],
            ),
          ],
        ),
      ),
    );
  }
}