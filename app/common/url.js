export function getURLParams(href, field){
	const reg = new RegExp('[?&]' + field + '=([^&]*)', 'i');
	const str = reg.exec(href);
	let parmas = str?.[1];
	if (parmas !== null) {
		return parmas;
	} else {
		return null;
	}
};