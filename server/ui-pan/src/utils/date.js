import { format, isToday, isYesterday, parseISO, subDays } from 'date-fns';
import { zhCN } from 'date-fns/locale';

export function formatDate(dateString) {
    if (!dateString) return '';

    const date = parseISO(dateString);

    if (isToday(date)) {
        return `今天 ${format(date, 'HH:mm', { locale: zhCN })}`;
    } else if (isYesterday(date)) {
        return `昨天 ${format(date, 'HH:mm', { locale: zhCN })}`;
    } else if (date > subDays(new Date(), 7)) {
        return format(date, 'EEEE HH:mm', { locale: zhCN });
    } else if (date.getTime() > subDays(new Date(), 365).getTime()) {
        return format(date, 'MM月dd日 HH:mm', { locale: zhCN });
    } else {
        return format(date, 'yyyy年MM月dd日 HH:mm', { locale: zhCN });
    }
}