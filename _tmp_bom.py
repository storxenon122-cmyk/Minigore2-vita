d = open('sce_sys/livearea/contents/template.xml', 'rb').read()
if d[:3] == b'\xef\xbb\xbf':
    open('sce_sys/livearea/contents/template.xml', 'wb').write(d[3:])
    print('BOM stripped')
else:
    print('no BOM')
print('first bytes:', open('sce_sys/livearea/contents/template.xml', 'rb').read(20))