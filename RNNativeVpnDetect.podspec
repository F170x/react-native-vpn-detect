require 'json'

package = JSON.parse(File.read(File.join(__dir__, 'package.json')))

Pod::Spec.new do |s|
  s.name           = "RNNativeVpnDetect"
  s.version        = package['version']
  s.summary        = package['description']
  s.description    = package['description']
  s.license        = package['license']
  s.author         = package['author']
  s.homepage       = package['homepage']

  s.platforms      = { :ios => "13.4" }
  s.source_files   = 'ios/*.{h,mm}'
  s.source         = { :git => 'https://github.com/kzlsnn/react-native-vpn-detect.git' }

  install_modules_dependencies(s)
end
