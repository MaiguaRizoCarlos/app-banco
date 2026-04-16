function fn() {
  var port = karate.properties['karate.server.port'] || '8080';
  return { baseUrl: 'http://127.0.0.1:' + port };
}
